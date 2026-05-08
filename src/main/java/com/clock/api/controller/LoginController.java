package com.clock.api.controller;

import cn.hutool.core.lang.UUID;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.clock.api.common.ReturnMsg;
import com.clock.api.common.util.MailUtil;
import com.clock.api.dto.ManageDTO;
import com.clock.api.service.ManageService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * @description: 后台管理登录控制器
 * @author: wuming
 * @Create: 2025.03.07 13:06:12
 */
@RestController
@RequestMapping("/manage/login")
public class LoginController {

    static Map<String, String> userInfoMap = new HashMap<>();
    static Map<String, String> codeMap = new HashMap<>();

    @Autowired
    private ManageService manageService;

    @PostMapping
    public ReturnMsg manageLogin(@RequestBody Map<String, String> param) {
        if (StrUtil.isEmpty(param.get("username")) || StrUtil.isEmpty(param.get("password"))) {
            return ReturnMsg.error("用户名或密码错误!");
        }
        ManageDTO manageDTO = new ManageDTO();
        manageDTO.setUsername(param.get("username"));
        manageDTO.setPassword(param.get("password"));
        QueryWrapper<ManageDTO> manageDTOQueryWrapper = new QueryWrapper<>(manageDTO);
        manageDTOQueryWrapper.last("limit 1");
        ManageDTO adminDTOS = manageService.getOne(manageDTOQueryWrapper);
        if (adminDTOS == null) return ReturnMsg.error("用户名或密码错误!");
        Map<String, Object> map = new HashMap<>();
        map.put("avatar", StrUtil.isNotBlank(adminDTOS.getHeadImg()) ? adminDTOS.getHeadImg() : "https://wpimg.wallstcn.com/f778738c-e4f8-4870-b634-56703b4acafe.gif");
        map.put("introduction", adminDTOS.getNickname() + ",你好!");
        map.put("name", adminDTOS.getNickname());
        map.put("id", adminDTOS.getId());
        map.put("roles", Arrays.asList("admin"));
        Map<String, String> returnMap = new HashMap<>();
        String uuid = UUID.randomUUID().toString();
        returnMap.put("token", uuid);
        userInfoMap.put(uuid, JSON.toJSONString(map));
        return ReturnMsg.ok(returnMap);
    }

    @GetMapping
    public ReturnMsg getUserInfo(@RequestParam("token") String token) {
        if (!userInfoMap.containsKey(token)) return ReturnMsg.error(401, "尚未登录,请重新登录!");
        return ReturnMsg.ok(JSON.parse(userInfoMap.get(token)));
    }

    @GetMapping("/logout")
    public ReturnMsg logout(@RequestParam("token") String token) {
        userInfoMap.remove(token);
        return ReturnMsg.ok();
    }

    public static String generateFourDigitCode() {
        // 创建 Random 对象
        Random random = new Random();
        // 生成 0 到 9999 之间的随机整数
        int code = random.nextInt(9000) + 1000;
        // 将整数转换为字符串
        return String.valueOf(code);
    }


    @Data
    static class Code {

        private String code;

        private Long startTime;

    }

    @Autowired
    private MailUtil mailUtil;

    @GetMapping("/sendCode/{email}")
    public ReturnMsg sendCode(@PathVariable String email) {
        String code = generateFourDigitCode();
        Code codeEntity = new Code();
        codeEntity.setStartTime(System.currentTimeMillis());
        codeEntity.setCode(code);
        codeMap.put(email, JSON.toJSONString(codeEntity));
        String str = "您本次的验证码为：" + code + "验证码5分钟之内有效！";
        mailUtil.sendSimpleMail(email, "健康打卡小程序邮箱验证码", str);
        return ReturnMsg.ok();
    }


    @GetMapping("/checkEmail/{email}/{code1}")
    public ReturnMsg checkEmail(@PathVariable("email") String email, @PathVariable("code1") String code1) {
        String str = codeMap.get(email);
        if (StrUtil.isEmpty(str)) {
            return ReturnMsg.ok(false);
        }
        Code code = JSONObject.parseObject(str, Code.class);
        long currentTimeMillis = System.currentTimeMillis();
        System.out.println(currentTimeMillis);
        System.out.println(code.getStartTime());
        if ((currentTimeMillis - code.getStartTime()) > 300000) {
            return ReturnMsg.ok(false);
        }
        if (!code.getCode().equals(code1)) {
            return ReturnMsg.ok(false);
        }
        return ReturnMsg.ok(true);
    }

}
