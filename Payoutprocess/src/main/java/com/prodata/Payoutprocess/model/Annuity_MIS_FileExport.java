package com.prodata.Payoutprocess.model;

public class Annuity_MIS_FileExport {

    private String contNo;
    private String date;
    private String clientId;
    private String prn;
    private String amt;
    private String mode;

    public Annuity_MIS_FileExport() {

    }

    public Annuity_MIS_FileExport(String contNo,
                                  String date,
                                  String clientId,
                                  String prn,
                                  String amt,
                                  String mode) {

        this.contNo = contNo;
        this.date = date;
        this.clientId = clientId;
        this.prn = prn;
        this.amt = amt;
        this.mode = mode;
    }

    public String getContNo() {
        return contNo;
    }

    public void setContNo(String contNo) {
        this.contNo = contNo;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public String getPrn() {
        return prn;
    }

    public void setPrn(String prn) {
        this.prn = prn;
    }

    public String getAmt() {
        return amt;
    }

    public void setAmt(String amt) {
        this.amt = amt;
    }

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    @Override
    public String toString() {
        return "Annuity_MIS_FileExport [contNo=" + contNo
                + ", date=" + date
                + ", clientId=" + clientId
                + ", prn=" + prn
                + ", amt=" + amt
                + ", mode=" + mode + "]";
    }
} 