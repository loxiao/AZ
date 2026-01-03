package com.example.administrator.client2025.entity;

public class ServerUrl {

    public String  host;
    public String  picPath;

    public String  login;
    public String  addPic;
    public String  getAllAdmin;
    public String  registerAdmin;
    public String  editAdmin;
    public String  deleteAdmin;

    public ServerUrl() {
    }

    public void changeUrl(String ip) {
        host			=ip;
        picPath         =host+"upimages/";

        login           =host+"LoginServlet";
        addPic          =host+"admin/AddPic";
        getAllAdmin     =host+"admin/GetAll";
        registerAdmin   =host+"admin/Register";
        editAdmin       =host+"admin/Edit";
        deleteAdmin     =host+"admin/Delete";
    }

}