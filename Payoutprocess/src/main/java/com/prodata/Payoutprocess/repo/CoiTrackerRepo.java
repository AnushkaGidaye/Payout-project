package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.prodata.Payoutprocess.model.CoiTracker;

@Repository
public class CoiTrackerRepo {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<CoiTracker> getTrackerData() {

        String sql = "SELECT * FROM tbl_CoiTracker ORDER BY id";

        return jdbcTemplate.query(sql, (rs, rowNum) -> {

            CoiTracker tracker = new CoiTracker();

            tracker.setSrNo(rs.getString("sr_no"));
            tracker.setActivities(rs.getString("activities"));
            tracker.setProductivity(rs.getString("productivity"));
            tracker.setAveVol(rs.getString("ave_vol"));
            tracker.setProcessingTimeMins(rs.getString("processing_time_mins"));
            tracker.setActualTime(rs.getString("actual_time"));
            tracker.setAutomation(rs.getString("automation"));

            tracker.setPrathami(rs.getString("Prathami"));
            tracker.setPrathamiIndProd(rs.getString("Prathami_IndProd"));

            tracker.setGauri(rs.getString("Gauri"));
            tracker.setGauriIndProd(rs.getString("Gauri_IndProd"));

            tracker.setVina(rs.getString("Vina"));
            tracker.setVinaIndProd(rs.getString("Vina_IndProd"));

            tracker.setMeghana(rs.getString("Meghana"));
            tracker.setMeghanaIndProd(rs.getString("Meghana_IndProd"));

            tracker.setDiksha(rs.getString("Diksha"));
            tracker.setDikshaIndProd(rs.getString("Diksha_IndProd"));

            tracker.setReeya(rs.getString("Reeya"));
            tracker.setReeyaIndProd(rs.getString("Reeya_IndProd"));

            tracker.setJagdish(rs.getString("Jagdish"));
            tracker.setJagdishIndProd(rs.getString("Jagdish_IndProd"));

            tracker.setBhoomi(rs.getString("Bhoomi"));
            tracker.setBhoomiIndProd(rs.getString("Bhoomi_IndProd"));

            tracker.setSatish(rs.getString("Satish"));
            tracker.setSatishIndProd(rs.getString("Satish_IndProd"));

            tracker.setSeema(rs.getString("Seema"));
            tracker.setSeemaIndProd(rs.getString("Seema_IndProd"));

            tracker.setRiya(rs.getString("Riya"));
            tracker.setRiyaIndProd(rs.getString("Riya_IndProd"));

            return tracker;
        });
    }

    public void updateEmployeeData(
            String srNo,
            String employeeName,
            String employeeValue,
            String employeeIndProd) {

        String columnName = null;
        String indProdColumn = null;

        if ("Gauri".equalsIgnoreCase(employeeName)) {

            columnName = "Gauri";
            indProdColumn = "Gauri_IndProd";

        } else if ("Prathami".equalsIgnoreCase(employeeName)) {

            columnName = "Prathami";
            indProdColumn = "Prathami_IndProd";

        } else if ("Vina".equalsIgnoreCase(employeeName)) {

            columnName = "Vina";
            indProdColumn = "Vina_IndProd";

        } else if ("Meghana".equalsIgnoreCase(employeeName)) {

            columnName = "Meghana";
            indProdColumn = "Meghana_IndProd";

        } else if ("Diksha".equalsIgnoreCase(employeeName)) {

            columnName = "Diksha";
            indProdColumn = "Diksha_IndProd";

        } else if ("Reeya".equalsIgnoreCase(employeeName)) {

            columnName = "Reeya";
            indProdColumn = "Reeya_IndProd";

        } else if ("Jagdish".equalsIgnoreCase(employeeName)) {

            columnName = "Jagdish";
            indProdColumn = "Jagdish_IndProd";

        } else if ("Bhoomi".equalsIgnoreCase(employeeName)) {

            columnName = "Bhoomi";
            indProdColumn = "Bhoomi_IndProd";

        } else if ("Satish".equalsIgnoreCase(employeeName)) {

            columnName = "Satish";
            indProdColumn = "Satish_IndProd";

        } else if ("Seema".equalsIgnoreCase(employeeName)) {

            columnName = "Seema";
            indProdColumn = "Seema_IndProd";

        } else if ("Riya".equalsIgnoreCase(employeeName)) {

            columnName = "Riya";
            indProdColumn = "Riya_IndProd";

        } else {

            return;
        }

        String sql = "UPDATE tbl_CoiTracker "
                   + "SET " + columnName + " = ?, "
                   + indProdColumn + " = ? "
                   + "WHERE sr_no = ?";

        jdbcTemplate.update(
                sql,
                employeeValue,
                employeeIndProd,
                srNo);
    }
}