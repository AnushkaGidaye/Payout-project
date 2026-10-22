package com.prodata.Payoutprocess.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.CoiTracker;
import com.prodata.Payoutprocess.repo.CoiTrackerRepo;

@Service
public class CoiTrackerService {

    @Autowired
    private CoiTrackerRepo coiTrackerRepo;

    // Admin - all employee data 
    public List<CoiTracker> getTrackerData() {

        return coiTrackerRepo.getTrackerData();
    }

    // User - only logged-in employee data
    public List<CoiTracker> getTrackerData(String employeeName) {

        List<CoiTracker> trackerData =
                coiTrackerRepo.getTrackerData();

        for (CoiTracker tracker : trackerData) {

            if ("Gauri".equalsIgnoreCase(employeeName)) {

                tracker.setEmployeeValue(tracker.getGauri());
                tracker.setEmployeeIndProd(tracker.getGauriIndProd());

            } else if ("Prathami".equalsIgnoreCase(employeeName)) {

                tracker.setEmployeeValue(tracker.getPrathami());
                tracker.setEmployeeIndProd(tracker.getPrathamiIndProd());

            } else if ("Vina".equalsIgnoreCase(employeeName)) {

                tracker.setEmployeeValue(tracker.getVina());
                tracker.setEmployeeIndProd(tracker.getVinaIndProd());

            } else if ("Meghana".equalsIgnoreCase(employeeName)) {

                tracker.setEmployeeValue(tracker.getMeghana());
                tracker.setEmployeeIndProd(tracker.getMeghanaIndProd());

            } else if ("Diksha".equalsIgnoreCase(employeeName)) {

                tracker.setEmployeeValue(tracker.getDiksha());
                tracker.setEmployeeIndProd(tracker.getDikshaIndProd());

            } else if ("Reeya".equalsIgnoreCase(employeeName)) {

                tracker.setEmployeeValue(tracker.getReeya());
                tracker.setEmployeeIndProd(tracker.getReeyaIndProd());

            } else if ("Jagdish".equalsIgnoreCase(employeeName)) {

                tracker.setEmployeeValue(tracker.getJagdish());
                tracker.setEmployeeIndProd(tracker.getJagdishIndProd());

            } else if ("Bhoomi".equalsIgnoreCase(employeeName)) {

                tracker.setEmployeeValue(tracker.getBhoomi());
                tracker.setEmployeeIndProd(tracker.getBhoomiIndProd());

            } else if ("Satish".equalsIgnoreCase(employeeName)) {

                tracker.setEmployeeValue(tracker.getSatish());
                tracker.setEmployeeIndProd(tracker.getSatishIndProd());

            } else if ("Seema".equalsIgnoreCase(employeeName)) {

                tracker.setEmployeeValue(tracker.getSeema());
                tracker.setEmployeeIndProd(tracker.getSeemaIndProd());

            } else if ("Riya".equalsIgnoreCase(employeeName)) {

                tracker.setEmployeeValue(tracker.getRiya());
                tracker.setEmployeeIndProd(tracker.getRiyaIndProd());
            }
        }

        return trackerData;
    }

    // Update logged-in employee data
    public void updateEmployeeData(
            String srNo,
            String employeeName,
            String employeeValue,
            String employeeIndProd) {

        coiTrackerRepo.updateEmployeeData(
                srNo,
                employeeName,
                employeeValue,
                employeeIndProd);
    }
}