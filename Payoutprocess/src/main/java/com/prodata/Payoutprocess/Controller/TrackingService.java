package com.prodata.Payoutprocess.Controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;


@Service
public class TrackingService {


    private final JdbcTemplate jdbcTemplate;

    public TrackingService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Map<String, Integer> getTrackingCounts() {
        Map<String, Integer> countMap = new HashMap<>();

        // Queries for different tables
        countMap.put("T180", jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM payoutfile WHERE CONVERT(DATE, processdate, 103) = CAST(GETDATE() AS DATE) AND processdate IS NOT NULL",
            Integer.class));

        countMap.put("T30", jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM tbl_payoutfileT30 WHERE CONVERT(DATE, T30_ProcessDate, 103) = CAST(GETDATE() AS DATE) AND T30_ProcessDate IS NOT NULL",
            Integer.class));

        countMap.put("T04", jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM tbl_payoutfileT04 WHERE CONVERT(DATE, T04_ProcessDate, 103) = CAST(GETDATE() AS DATE) AND T04_ProcessDate IS NOT NULL",
            Integer.class));

        countMap.put("T01", jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM tbl_payoutfileT01 WHERE CONVERT(DATE, T01_ProcessDate, 103) = CAST(GETDATE() AS DATE) AND T01_ProcessDate IS NOT NULL",
            Integer.class));

        System.out.println("Tracking Counts: " + countMap); // Debugging Line

        
        return countMap;
    }
}