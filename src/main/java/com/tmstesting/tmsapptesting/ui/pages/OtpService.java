package com.tmstesting.tmsapptesting.ui.pages;

import com.mysql.cj.jdbc.JdbcConnection;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;

@Service
public class OtpService {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public OtpService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public String getOTPFromDatabase(String email) {
        String query = "select narvee_ats.otp.otp from narvee_ats.otp where narvee_ats.otp.tms_user_id = (select narvee_ats.tms_users.user_id from narvee_ats.tms_users where narvee_ats.tms_users.email = ?) order by narvee_ats.otp.id desc limit 1";
        try{
            return jdbcTemplate.queryForObject(query,new Object[]{email}, String.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

