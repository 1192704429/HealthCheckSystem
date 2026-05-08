package com.clock.api;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.clock.api.common.util.LocalDateTimeUtils;
import com.clock.api.common.util.MailUtil;
import com.clock.api.dto.WarnsDTO;
import com.clock.api.service.WarnsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

import java.time.LocalDateTime;
import java.util.List;

/**
* @description: 主启动类
* @author: wuming
* @create: 2025.03.07 13:06:12
*/
@MapperScan("com.clock.api.dao")
@SpringBootApplication
@EnableScheduling
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Autowired
    private WarnsService warnsService;


    @Autowired
    private MailUtil mailUtil;


    /**
     * 每分钟执行一次
     */
    @Scheduled(cron = "0 * * * * ?")
    public void cronTask() {
        WarnsDTO warnsDTO = new WarnsDTO();
        warnsDTO.setStatus(1);
        List<WarnsDTO> warnsDTOS = warnsService.findList(warnsDTO);
        if(CollectionUtil.isNotEmpty(warnsDTOS)) {
            for (WarnsDTO dto : warnsDTOS) {
                String logTime = dto.getLogTime();
                String formatted = LocalDateTimeUtils.formatTime(LocalDateTime.now(), LocalDateTimeUtils.HH_mm);
                if(formatted.equals(logTime)) {
                    String email = dto.getEmail();
                    if(StrUtil.isNotEmpty(email)) {
                        String str = "温馨提醒，请前往健康小程序记录今日健康记录！";
                        mailUtil.sendSimpleMail(email, "每日健康记录打卡提醒", str);
                    }
                }
            }
        }
        System.out.println("消息提醒结束");
    }


}
