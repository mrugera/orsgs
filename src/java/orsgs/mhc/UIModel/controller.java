/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package orsgs.mhc.UIModel;

import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
//import javax.faces.bean.SessionScoped;
//import javax.faces.bean.ViewScoped;
import javax.faces.component.behavior.FacesBehavior;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpSession;
import org.hibernate.annotations.NaturalId;
import orsgs.mhc.Dao.DamagedGoodDao;
import orsgs.mhc.Dao.DepartmentDao;
import orsgs.mhc.Dao.EmployeeDao;
import orsgs.mhc.Dao.GoodDao;
import orsgs.mhc.Dao.RequestCartDao;
import orsgs.mhc.Dao.RequestCartListDao;
import orsgs.mhc.Dao.RequisitionCartDao;
import orsgs.mhc.Dao.GoodListDao;
import orsgs.mhc.Dao.ReturnCartDao;
import orsgs.mhc.Dao.ReturnCartListDao;
import orsgs.mhc.Dao.RequisitionServiceCartDao;
import orsgs.mhc.Dao.RequisitionServiceCartListDao;
import orsgs.mhc.Dao.ReturnTableDao;
import orsgs.mhc.Dao.ServicesDao;
import orsgs.mhc.Domain.DamagedGood;

import orsgs.mhc.Domain.Department;
import orsgs.mhc.Domain.Employee;
import orsgs.mhc.Domain.Good;
import orsgs.mhc.Domain.RequestCart;
import orsgs.mhc.Domain.RequestCartList;
import orsgs.mhc.Domain.Requisition;
import orsgs.mhc.Domain.RequisitionCart;
import orsgs.mhc.Domain.GoodList;
import orsgs.mhc.Domain.ReturnCart;
import orsgs.mhc.Domain.ReturnCartList;
import orsgs.mhc.Domain.RequisitionServiceCart;
import orsgs.mhc.Domain.RequisitionServiceCartList;
import orsgs.mhc.Domain.ReturnTable;
import orsgs.mhc.Domain.Services;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.pdf.draw.LineSeparator;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.faces.context.ExternalContext;
import orsgs.mhc.Dao.GoodinstoreDao;
import orsgs.mhc.Domain.Goodinstore;

//import sun.invoke.empty.Empty;
/**
 *
 * @author ElitBook
 */
@ManagedBean(name = "MHCController")
@SessionScoped
public class controller {

    private String navigationpages;
    private String staffpage;
    private String hrpage;
    private String deptpage;
    private String dafpage;
    private String seopage;
    private String id;
    private String rserv;
    private Date startdate;
    private Date enddate;

    private Employee employee = new Employee();
//    private Employee employeelogin = new Employee();
    private EmployeeDao ed = new EmployeeDao();
    private List<Employee> allEmployeebyDepartment = new ArrayList<>();

    private Good good = new Good();
    private GoodDao gdao = new GoodDao();
    private List<Good> listedeGoodExisting = new ArrayList<>();

    private List<Employee> empList = new ArrayList<>();

    private Department department = new Department();
    private DepartmentDao deptdao = new DepartmentDao();
    private List<Department> existingDepartment = new ArrayList<>();

    private RequestCart requestcart = new RequestCart();
    private RequestCartDao cartDao = new RequestCartDao();
    private List<RequestCart> recaList = new ArrayList<>();

    private List<RequestCart> listedeRequestAccordingApplicant = new ArrayList<>();
    private List<RequestCart> listedeRequestHR = new ArrayList<>();
    private List<RequestCart> listedeRequestDept = new ArrayList<>();
    private List<RequestCart> listedeRequestHRApproval = new ArrayList<>();
    private List<RequestCart> listedeCommentedRequestApplicant = new ArrayList<>();
    private List<RequestCart> listedePendingRequest = new ArrayList<>();
    private List<RequestCart> listeApprovedRequestApplicant = new ArrayList<>();
    private List<RequestCart> listeApprovedRequestDepartment = new ArrayList<>();

    private RequestCartList requestcartList = new RequestCartList();
    private RequestCartListDao cartListDao = new RequestCartListDao();
    private List<RequestCartList> listedeCart = new ArrayList<>();
    private List<RequestCartList> listedeCartAccordingApplicant = new ArrayList<>();

    private List<Good> listedeGood = new ArrayList<>();

    private ReturnCart returncart = new ReturnCart();
    private List<ReturnCart> listedeReturnDept = new ArrayList<>();
    private ReturnCartList returncartlist = new ReturnCartList();
    private List<ReturnCartList> listedeRetour = new ArrayList<>();

    private ReturnCartDao returncartDao = new ReturnCartDao();
    private ReturnCartListDao returncartlistDao = new ReturnCartListDao();

    private RequisitionCart requisitioncart = new RequisitionCart();
    private RequisitionCartDao requisitioncartDao = new RequisitionCartDao();
    private List<RequisitionCart> listedeRequisitionGoodHR = new ArrayList<>();
    private List<RequisitionCart> listedeRequisitionGoodDept = new ArrayList<>();
    private List<RequisitionCart> listedePendingDafrequisition = new ArrayList<>();
    private List<RequisitionCart> listedePendingSEOrequisition = new ArrayList<>();
    private List<RequisitionCart> listedeCommentedRequisitionGoodHR = new ArrayList<>();
    private List<RequisitionCart> listeAllapprovedRequiGood = new ArrayList<>();
    private List<RequisitionCart> listeAllapprovedGoodRequiDaf = new ArrayList<>();
    private List<RequisitionCart> listeAllapprovedGoodRequiSeo = new ArrayList<>();

    private GoodList goodlist = new GoodList();
    private GoodListDao goodlistdao = new GoodListDao();
    private List<GoodList> listeDeGood = new ArrayList<>();
    private List<GoodList> listedeGoodListApproved = new ArrayList<>();

    private RequisitionServiceCartList requiservicecartlist = new RequisitionServiceCartList();
    private List<RequisitionServiceCartList> listedeservice = new ArrayList<>();
    private RequisitionServiceCartListDao requiservicecartlistdao = new RequisitionServiceCartListDao();

    private RequisitionServiceCart requiservicecart = new RequisitionServiceCart();
    private RequisitionServiceCartDao requiservicecartdao = new RequisitionServiceCartDao();
    private List<RequisitionServiceCart> listedeRequisitionServiceDept = new ArrayList<>();
    private List<RequisitionServiceCart> listedePendingDafServiceRequi = new ArrayList<>();
    private List<RequisitionServiceCart> listedePendingServiceSEOrequisition = new ArrayList<>();
    private List<RequisitionServiceCart> listedeRequisitionServiceAccordingHRApprove = new ArrayList<>();
    private List<RequisitionServiceCart> listeofPendingServiceRequisitionApplicant = new ArrayList<>();
    private List<RequisitionServiceCart> listeofApprovedServiceRequisitionApplicant = new ArrayList<>();
    private List<RequisitionServiceCart> listeAllapprovedServiceDept = new ArrayList<>();
    private List<RequisitionServiceCart> listeAllapprovedServiceRequiDaf = new ArrayList<>();
    private List<RequisitionServiceCart> listeAllapprovedServiceRequiSeo = new ArrayList<>();
    private List<RequisitionServiceCart> listeofCommentedServiceRequisitionApplicant = new ArrayList<>();

    private ReturnTable returntable = new ReturnTable();
    private ReturnTableDao returntableDao = new ReturnTableDao();
    private List<ReturnTable> listeofApprovedReturn = new ArrayList<>();
    private List<ReturnTable> listeofPendingReturn = new ArrayList<>();

    private Goodinstore goodinstore = new Goodinstore();
    private GoodinstoreDao goodinstoredao = new GoodinstoreDao();

    private Services services = new Services();
    private ServicesDao sd = new ServicesDao();

    private DamagedGood damagedgood = new DamagedGood();
    private DamagedGoodDao dameDao = new DamagedGoodDao();

    private int takeGoodCode;
//    private List<RequestCartList> bringAllrequestCartList=new RequestCartListDao().getRequestCartListCode(Integer.SIZE)

    private String deptDecision = "pending";
    private String logisticDecision = "pending";
    private String dafDecision = "pending";
    private String seoDecision = "pending";
    private String requestSta = "pending";
    private String logedInusername = "";
    private String logedInID = "";
    private String logName = "";
    private String stateItems = "active";
    private String newPassword;
    private String currentPassword;
    private String comparePassword;
    private String gdCo;
    private String emId;
    private String deptNameDisplay;

    private String action;

    public String getEmId() {
        return emId;
    }

    public void setEmId(String emId) {
        this.emId = emId;
    }

    public Date getStartdate() {
        return startdate;
    }

    public void setStartdate(Date startdate) {
        this.startdate = startdate;
    }

    public Date getEnddate() {
        return enddate;
    }

    public void setEnddate(Date enddate) {
        this.enddate = enddate;
    }

    public List<RequisitionServiceCart> getListeofCommentedServiceRequisitionApplicant() {
        return listeofCommentedServiceRequisitionApplicant;
    }

    public void setListeofCommentedServiceRequisitionApplicant(List<RequisitionServiceCart> listeofCommentedServiceRequisitionApplicant) {
        this.listeofCommentedServiceRequisitionApplicant = listeofCommentedServiceRequisitionApplicant;
    }

    public List<ReturnTable> getListeofPendingReturn() {
        return listeofPendingReturn;
    }

    public List<RequisitionServiceCart> getListeAllapprovedServiceRequiSeo() {
        return listeAllapprovedServiceRequiSeo;
    }

    public String getGdCo() {
        return gdCo;
    }

    public void setGdCo(String gdCo) {
        this.gdCo = gdCo;
    }

    public String getRserv() {
        return rserv;
    }

    public void setRserv(String rserv) {
        this.rserv = rserv;
    }

    public void setListeAllapprovedServiceRequiSeo(List<RequisitionServiceCart> listeAllapprovedServiceRequiSeo) {
        this.listeAllapprovedServiceRequiSeo = listeAllapprovedServiceRequiSeo;
    }

    public List<RequisitionCart> getListeAllapprovedGoodRequiSeo() {
        return listeAllapprovedGoodRequiSeo;
    }

    public void setListeAllapprovedGoodRequiSeo(List<RequisitionCart> listeAllapprovedGoodRequiSeo) {
        this.listeAllapprovedGoodRequiSeo = listeAllapprovedGoodRequiSeo;
    }

    public List<RequisitionServiceCart> getListeAllapprovedServiceRequiDaf() {
        return listeAllapprovedServiceRequiDaf;
    }

    public void setListeAllapprovedServiceRequiDaf(List<RequisitionServiceCart> listeAllapprovedServiceRequiDaf) {
        this.listeAllapprovedServiceRequiDaf = listeAllapprovedServiceRequiDaf;
    }

    public List<RequisitionServiceCart> getListeAllapprovedServiceDept() {
        return listeAllapprovedServiceDept;
    }

    public List<RequisitionCart> getListeAllapprovedGoodRequiDaf() {
        return listeAllapprovedGoodRequiDaf;
    }

    public void setListeAllapprovedGoodRequiDaf(List<RequisitionCart> listeAllapprovedGoodRequiDaf) {
        this.listeAllapprovedGoodRequiDaf = listeAllapprovedGoodRequiDaf;
    }

    public void setListeAllapprovedServiceDept(List<RequisitionServiceCart> listeAllapprovedServiceDept) {
        this.listeAllapprovedServiceDept = listeAllapprovedServiceDept;
    }

    public void setListeofPendingReturn(List<ReturnTable> listeofPendingReturn) {
        this.listeofPendingReturn = listeofPendingReturn;
    }

    public List<RequestCart> getListeApprovedRequestDepartment() {
        return listeApprovedRequestDepartment;
    }

    public void setListeApprovedRequestDepartment(List<RequestCart> listeApprovedRequestDepartment) {
        this.listeApprovedRequestDepartment = listeApprovedRequestDepartment;
    }

    public List<RequisitionServiceCart> getListeofApprovedServiceRequisitionApplicant() {
        return listeofApprovedServiceRequisitionApplicant;
    }

    public void setListeofApprovedServiceRequisitionApplicant(List<RequisitionServiceCart> listeofApprovedServiceRequisitionApplicant) {
        this.listeofApprovedServiceRequisitionApplicant = listeofApprovedServiceRequisitionApplicant;
    }

    public List<RequisitionServiceCart> getListeofPendingServiceRequisitionApplicant() {
        return listeofPendingServiceRequisitionApplicant;
    }

    public void setListeofPendingServiceRequisitionApplicant(List<RequisitionServiceCart> listeofPendingServiceRequisitionApplicant) {
        this.listeofPendingServiceRequisitionApplicant = listeofPendingServiceRequisitionApplicant;
    }

    public List<RequestCart> getListeApprovedRequestApplicant() {
        return listeApprovedRequestApplicant;
    }

    public void setListeApprovedRequestApplicant(List<RequestCart> listeApprovedRequestApplicant) {
        this.listeApprovedRequestApplicant = listeApprovedRequestApplicant;
    }

    public List<RequestCart> allApprovedRequestHR() {
        return new RequestCartDao().getallApprovedRequestHR();
    }

    public List<Employee> getAllEmployeebyDepartment() {
        return allEmployeebyDepartment;
    }

    public void setAllEmployeebyDepartment(List<Employee> allEmployeebyDepartment) {
        this.allEmployeebyDepartment = allEmployeebyDepartment;
    }

    public DamagedGood getDamagedgood() {
        return damagedgood;
    }

    public void setDamagedgood(DamagedGood damagedgood) {
        this.damagedgood = damagedgood;
    }

    public DamagedGoodDao getDameDao() {
        return dameDao;
    }

    public void setDameDao(DamagedGoodDao dameDao) {
        this.dameDao = dameDao;
    }

    public List<ReturnTable> getListeofApprovedReturn() {
        return listeofApprovedReturn;
    }

    public void setListeofApprovedReturn(List<ReturnTable> listeofApprovedReturn) {
        this.listeofApprovedReturn = listeofApprovedReturn;
    }

    public List<GoodList> getListedeGoodListApproved() {
        return listedeGoodListApproved;
    }

    public void setListedeGoodListApproved(List<GoodList> listedeGoodListApproved) {
        this.listedeGoodListApproved = listedeGoodListApproved;
    }

    public ReturnTable getReturntable() {
        returntable.setReturnCode(returnCode());
        return returntable;
    }

    public void setReturntable(ReturnTable returntable) {
        this.returntable = returntable;
    }

    public List<RequisitionServiceCart> getListedeRequisitionServiceAccordingHRApprove() {
        return listedeRequisitionServiceAccordingHRApprove;
    }

    public void setListedeRequisitionServiceAccordingHRApprove(List<RequisitionServiceCart> listedeRequisitionServiceAccordingHRApprove) {
        this.listedeRequisitionServiceAccordingHRApprove = listedeRequisitionServiceAccordingHRApprove;
    }

    public Services getServices() {
        return services;
    }

    public void setServices(Services services) {
        this.services = services;
    }

    public ServicesDao getSd() {
        return sd;
    }

    public void setSd(ServicesDao sd) {
        this.sd = sd;
    }

    public Goodinstore getGoodinstore() {
        return goodinstore;
    }

    public void setGoodinstore(Goodinstore goodinstore) {
        this.goodinstore = goodinstore;
    }

    public GoodinstoreDao getGoodinstoredao() {
        return goodinstoredao;
    }

    public void setGoodinstoredao(GoodinstoreDao goodinstoredao) {
        this.goodinstoredao = goodinstoredao;
    }

    public List<RequisitionServiceCart> getListedePendingServiceSEOrequisition() {
        return listedePendingServiceSEOrequisition;
    }

    public List<RequisitionServiceCart> fetchAllRequisitionService() {
        return new RequisitionServiceCartDao().allapprovedServicesRecord();
    }

    public List<RequisitionServiceCartList> fetchAllRequiServiceList() {
        return new RequisitionServiceCartListDao().allRequisitionServiceList();
    }

    public void setListedePendingServiceSEOrequisition(List<RequisitionServiceCart> listedePendingServiceSEOrequisition) {
        this.listedePendingServiceSEOrequisition = listedePendingServiceSEOrequisition;
    }

    public List<RequestCart> getListedeCommentedRequestApplicant() {
        return listedeCommentedRequestApplicant;
    }

    public void setListedeCommentedRequestApplicant(List<RequestCart> listedeCommentedRequestApplicant) {
        this.listedeCommentedRequestApplicant = listedeCommentedRequestApplicant;
    }

    public List<RequisitionServiceCart> getListedePendingDafServiceRequi() {
        return listedePendingDafServiceRequi;
    }

    public String getNewPassword() {
        return newPassword;
    }

    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }

    public String getCurrentPassword() {
        return currentPassword;
    }

    public void setCurrentPassword(String currentPassword) {
        this.currentPassword = currentPassword;
    }

    public String getComparePassword() {
        return comparePassword;
    }

    public void setComparePassword(String comparePassword) {
        this.comparePassword = comparePassword;
    }

//    public List<Good> getListedeGood() {
//        return listedeGood;
//    }
//
//    public void setListedeGood(List<Good> listedeGood) {
//        this.listedeGood = listedeGood;
//    }
    public void setListedePendingDafServiceRequi(List<RequisitionServiceCart> listedePendingDafServiceRequi) {
        this.listedePendingDafServiceRequi = listedePendingDafServiceRequi;
    }

    public List<RequisitionServiceCart> getListedeRequisitionServiceDept() {
        return listedeRequisitionServiceDept;
    }

    public void setListedeRequisitionServiceDept(List<RequisitionServiceCart> listedeRequisitionServiceDept) {
        this.listedeRequisitionServiceDept = listedeRequisitionServiceDept;
    }

    public RequisitionServiceCartList getRequiservicecartlist() {
        return requiservicecartlist;
    }

    public void setRequiservicecartlist(RequisitionServiceCartList requiservicecartlist) {
        this.requiservicecartlist = requiservicecartlist;
    }

    public RequisitionServiceCartListDao getRequiservicecartlistdao() {
        return requiservicecartlistdao;
    }

    public void setRequiservicecartlistdao(RequisitionServiceCartListDao requiservicecartlistdao) {
        this.requiservicecartlistdao = requiservicecartlistdao;
    }

    public RequisitionServiceCart getRequiservicecart() {
        requiservicecart.setRequiServNum(requiserviceNumber());
        return requiservicecart;
    }

    public void setRequiservicecart(RequisitionServiceCart requiservicecart) {
        this.requiservicecart = requiservicecart;
    }

    public RequisitionServiceCartDao getRequiservicecartdao() {
        return requiservicecartdao;
    }

    public void setRequiservicecartdao(RequisitionServiceCartDao requiservicecartdao) {
        this.requiservicecartdao = requiservicecartdao;
    }

    public List<RequisitionServiceCartList> getListedeservice() {
        return listedeservice;
    }

    public void setListedeservice(List<RequisitionServiceCartList> listedeservice) {
        this.listedeservice = listedeservice;
    }

    public List<RequestCart> getListedeRequestHRApproval() {
        return listedeRequestHRApproval;
    }

    public void setListedeRequestHRApproval(List<RequestCart> listedeRequestHRApproval) {
        this.listedeRequestHRApproval = listedeRequestHRApproval;
    }

    public String getLogedInusername() {
        return logedInusername;
    }

    public void setLogedInusername(String logusername) {
        this.logedInusername = logusername;
    }

    public List<RequestCart> getListedeRequestDept() {
        return listedeRequestDept;
    }

    public void setListedeRequestDept(List<RequestCart> listedeRequestDept) {
        this.listedeRequestDept = listedeRequestDept;
    }

    public List<RequisitionCart> getListedeCommentedRequisitionGoodHR() {
        return listedeCommentedRequisitionGoodHR;
    }

    public void setListedeCommentedRequisitionGoodHR(List<RequisitionCart> listedeCommentedRequisitionGoodHR) {
        this.listedeCommentedRequisitionGoodHR = listedeCommentedRequisitionGoodHR;
    }

    public List<RequisitionCart> getListedeRequisitionGoodDept() {
        return listedeRequisitionGoodDept;
    }

    public void setListedeRequisitionGoodDept(List<RequisitionCart> listedeRequisitionGoodDept) {
        this.listedeRequisitionGoodDept = listedeRequisitionGoodDept;
    }

    public List<RequisitionCart> getListedeRequisitionGoodHR() {
        return listedeRequisitionGoodHR;
    }

    public void setListedeRequisitionGoodHR(List<RequisitionCart> listedeRequisitionGoodHR) {
        this.listedeRequisitionGoodHR = listedeRequisitionGoodHR;
    }

    public List<RequisitionCart> getListedePendingDafrequisition() {
        return listedePendingDafrequisition;
    }

    public void setListedePendingDafrequisition(List<RequisitionCart> listedePendingDafrequisition) {
        this.listedePendingDafrequisition = listedePendingDafrequisition;
    }

    public List<ReturnCart> getListedeReturnDept() {
        return listedeReturnDept;
    }

    public void setListedeReturnDept(List<ReturnCart> listedeReturnDept) {
        this.listedeReturnDept = listedeReturnDept;
    }

    public List<RequisitionCart> getListeAllapprovedRequiGood() {
        return listeAllapprovedRequiGood;
    }

    public void setListeAllapprovedRequiGood(List<RequisitionCart> listeAllapprovedRequiGood) {
        this.listeAllapprovedRequiGood = listeAllapprovedRequiGood;
    }

    public List<RequisitionCart> getListedePendingSEOrequisition() {
        return listedePendingSEOrequisition;
    }

    public List<GoodList> getListeDeGood() {
        return listeDeGood;
    }

    public void setListeDeGood(List<GoodList> listeDeGood) {
        this.listeDeGood = listeDeGood;
    }

    public void setListedePendingSEOrequisition(List<RequisitionCart> listedePendingSEOrequisition) {
        this.listedePendingSEOrequisition = listedePendingSEOrequisition;
    }

    public List<Good> getListedeGood() {
        return listedeGood;
    }

    public void setListedeGood(List<Good> listedeGood) {
        this.listedeGood = listedeGood;
    }

//    public Employee getEmployeelogin() {
//        return employeelogin;
//    }
//
//    public void setEmployeelogin(Employee employeelogin) {
//        this.employeelogin = employeelogin;
//    }
    public int getTakeGoodCode() {
        return takeGoodCode;
    }

    public void setTakeGoodCode(int takeGoodCode) {
        this.takeGoodCode = takeGoodCode;
    }

    public String getStateItems() {
        return stateItems;
    }

    public void setStateItems(String stateItems) {
        this.stateItems = stateItems;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public void takeAllGoodList(GoodList rql) {
        this.goodlist = rql;

    }

    public void takeAllServiceCartLIst(RequisitionServiceCartList rsl) {
        this.requiservicecartlist = rsl;
    }
    private String an;

    public String getAn() {
        return an;
    }

    public void setAn(String an) {
        this.an = an;
    }

    public void takeServiceID(String in) {
        this.an = in;
        in = "ListeServiceRequisition.xhtml";
        hrpage = in;
    }

    public String getDeptNameDisplay() {
        return deptNameDisplay;
    }

    public void setDeptNameDisplay(String deptNameDisplay) {
        this.deptNameDisplay = deptNameDisplay;
    }

    private String ha;

    public String getHa() {
        return ha;
    }

    public void setHa(String ha) {
        this.ha = ha;
    }

    public void gowithServiceID(String hap) {
        this.ha = hap;
        hap = "confirmServiceRequisitionHR.xhtml";
        hrpage = hap;
    }
    private String sid;

    public String getSid() {
        return sid;
    }

    public void setSid(String sid) {
        this.sid = sid;
    }

    public void gowithSerIDcommented(String servid) {
        this.sid = servid;
        servid = "confirmeditedservice.xhtml";
        staffpage = servid;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public List<Good> getListedeGoodExisting() {
        return listedeGoodExisting;
    }

    public void setListedeGoodExisting(List<Good> listedeGoodExisting) {
        this.listedeGoodExisting = listedeGoodExisting;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public ReturnCart getReturncart() {
        return returncart;
    }

    public void setReturncart(ReturnCart returncart) {
        this.returncart = returncart;
    }

    public String getHrpage() {
        return hrpage;
    }

    public void setHrpage(String hrpage) {
        this.hrpage = hrpage;
    }

    public String getDeptpage() {
        return deptpage;
    }

    public void setDeptpage(String deptpage) {
        this.deptpage = deptpage;
    }

    public String getDafpage() {
        return dafpage;
    }

    public void setDafpage(String dafpage) {
        this.dafpage = dafpage;
    }

    public String getSeopage() {
        return seopage;
    }

    public void setSeopage(String seopage) {
        this.seopage = seopage;
    }

    public List<RequestCart> getListedeRequestHR() {
        return listedeRequestHR;
    }

    public void setListedeRequestHR(List<RequestCart> listedeRequestHR) {
        this.listedeRequestHR = listedeRequestHR;
    }

    public ReturnCartList getReturncartlist() {
        return returncartlist;
    }

    public void setReturncartlist(ReturnCartList returncartlist) {
        this.returncartlist = returncartlist;
    }

    public List<Department> getExistingDepartment() {
        return existingDepartment;
    }

    public void setExistingDepartment(List<Department> existingDepartment) {
        this.existingDepartment = existingDepartment;
    }

    public List<Department> listeofAllDepartment() {
        return deptdao.allDepartment();
    }

    public List<RequestCartList> getListedeCartAccordingApplicant() {
        return listedeCartAccordingApplicant;
    }

    public void setListedeCartAccordingApplicant(List<RequestCartList> listedeCartAccordingApplicant) {
        this.listedeCartAccordingApplicant = listedeCartAccordingApplicant;
    }

    public List<Employee> getEmpList() {
        return empList;
    }

    public void setEmpList(List<Employee> empList) {
        this.empList = empList;
    }

    public void removeRequestList(RequestCartList rlist) {
        try {
            for (Iterator<RequestCartList> iterator = listedeCart.iterator(); iterator.hasNext();) {
                RequestCartList r = iterator.next();
                if (r.getGood().getGoodName().equals(rlist.getGood().getGoodName())) {
                    iterator.remove();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void removeReturnList(ReturnCartList rlist) {
        try {
            for (Iterator<ReturnCartList> iterator = listedeRetour.iterator(); iterator.hasNext();) {
                ReturnCartList r = iterator.next();
                if (r.getRequestcartlist().getCartID().equals(rlist.getRequestcartlist().getCartID())) {
                    iterator.remove();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void removeGoodList(GoodList rlist) {
        try {
            for (Iterator<GoodList> iterator = listeDeGood.iterator(); iterator.hasNext();) {
                GoodList r = iterator.next();
                if (r.getGood().getGoodName().equals(rlist.getGood().getGoodName())) {
                    iterator.remove();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void removeServiceRequisitionList(RequisitionServiceCartList rlist) {
        try {
            for (Iterator<RequisitionServiceCartList> iterator = listedeservice.iterator(); iterator.hasNext();) {
                RequisitionServiceCartList r = iterator.next();
                if (r.getSupplierName().equals(rlist.getSupplierName())) {
                    iterator.remove();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public String getStaffpage() {
        return staffpage;
    }

    public void setStaffpage(String staffpage) {
        this.staffpage = staffpage;
    }

    public Good getGood() {
        return good;
    }

    public void setGood(Good good) {
        this.good = good;
    }

    public RequisitionCart getRequisitioncart() {
        requisitioncart.setRequisitionNum(requiGoodNumber());
        return requisitioncart;
    }

    public void setRequisitioncart(RequisitionCart requisitioncart) {
        this.requisitioncart = requisitioncart;
    }

    public GoodList getGoodlist() {
//        goodlist.setGoodNo("MHC");
        return goodlist;
    }

    public void setGoodlist(GoodList goodlist) {
        this.goodlist = goodlist;
    }

    public GoodListDao getGoodlistdao() {
        return goodlistdao;
    }

    public void setGoodlistdao(GoodListDao goodlistdao) {
        this.goodlistdao = goodlistdao;
    }

    public RequestCart getRequestcart() {
        requestcart.setRequestCode(requestcartCode());
        return requestcart;
    }

    public void setRequestcart(RequestCart requestcart) {
        this.requestcart = requestcart;
    }

    public List<ReturnCartList> getListedeRetour() {
        return listedeRetour;
    }

    public void setListedeRetour(List<ReturnCartList> listedeRetour) {
        this.listedeRetour = listedeRetour;
    }

    public RequestCartList getRequestcartList() {
//        requestcartList.setCartID(ItemNumber());
        return requestcartList;
    }

    public void setRequestcartList(RequestCartList requestcartList) {
        this.requestcartList = requestcartList;
    }

    public List<RequestCart> getListedeRequestAccordingApplicant() {
        return listedeRequestAccordingApplicant;
    }

    public void setListedeRequestAccordingApplicant(List<RequestCart> listedeRequestAccordingApplicant) {
        this.listedeRequestAccordingApplicant = listedeRequestAccordingApplicant;
    }

    public String logout() {
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        return "loginForm.xhtml";
    }

///////////////////////////////////////////////////////////
//    NAVIGATIONS
////////////////////////////////////////////////////////
    public void callAddEmployee() {
        navigationpages = "addEmployee.xhtml";

    }

    public void callViewEmployee() {
        seopage = "employeeViewAdmin.xhtml";

    }

    public void callViewRequisitionSecretary() {
        navigationpages = "viewRequisitionSecretary.xhtml";
    }

    public void callViewRequisition() {
        staffpage = "newServiceRequisitionForm.xhtml";
    }

    public void callPendingApplRequisition() {
        Employee e = ed.retrieveUsername(logedInusername);

        listeofPendingServiceRequisitionApplicant = new RequisitionServiceCartDao().getpendingRequisitionbyApplicant(e.getID());
        staffpage = "pendingServiceRequisition.xhtml";
    }

    public void callCommentedApplServiceRequi() {
        Employee e = ed.retrieveUsername(logedInusername);
        listeofCommentedServiceRequisitionApplicant = new RequisitionServiceCartDao().getcommentedServrequis(e.getID());
        staffpage = "commentedServiceRequisition.xhtml";
    }

    public void callApprovedServiceRequisitionApplicant() {
        Employee e = ed.retrieveUsername(logedInusername);
        listeofApprovedServiceRequisitionApplicant = new RequisitionServiceCartDao().getApprovedRequisitionbyApplicant(e.getID());
        staffpage = "approvedServiceApplicant.xhtml";
    }

    public void callViewRequisitionSEO() {
        seopage = "viewRequisitionSEO.xhtml";
    }

    public void allApprovedRequiGoodSeo() {
        listeAllapprovedGoodRequiSeo = new RequisitionCartDao().allApprovedGoodRequisiSeo();
        seopage = "approvedGoodRequiSeo.xhtml";
    }

    public void callServiceRequisitionSEO() {

        listedePendingServiceSEOrequisition = new RequisitionServiceCartDao().getPendingServiceRequisitionSEO("verified", "verified", "verified", "pending");
        seopage = "viewServiceRequisitionSEO.xhtml";
    }

    public void allApprovedServiceRequiSeo() {
        listeAllapprovedServiceRequiSeo = new RequisitionServiceCartDao().allApprovedServiceRequiSeo();
        seopage = "approvedServiceRequiSeo.xhtml";
    }

    public String getNavigationpages() {
        return navigationpages;
    }

    public void setNavigationpages(String navigationpages) {
        this.navigationpages = navigationpages;
    }

//    public void callViewRequest() {
//       // staffpage = "newRequestFormNEW.xhtml";
//    }
    public void callViewRequest() {
        staffpage = "newRequestApplicant.xhtml";
    }

    public void callStaffRequest() {
        Employee em = ed.retrieveUsername(employee.getUsername());
        listedeRequestAccordingApplicant = new RequestCartDao().getRecordApplicant(em.getID(), "pending");
        staffpage = "staffrequest.xhtml";
    }

    public void callApprovedRequest() {
        Employee e = ed.retrieveUsername(employee.getUsername());
        listeApprovedRequestApplicant = new RequestCartDao().getallApprovedRequest(e.getID());
        staffpage = "approvedRequestApplicant.xhtml";
    }

    public void allApprovedRequest() {
        hrpage = "allapprovedRequestHR.xhtml";
    }

    public void callApprovedrequestDepartment() {
        Employee e = ed.retrieveUsername(employee.getUsername());
        listeApprovedRequestDepartment = new RequestCartDao().getAllApprovedRequestAccordingDepartment(e.getDepartment().getDeptCode());
        deptpage = "approvedRequestDepartment.xhtml";
    }

    public void callCommentedRequestForm() {
        staffpage = "commentedRequestForm.xhtml";
    }

    public void callGoodsRequestedStaff() {
        staffpage = "staffStore.xhtml";
    }

    public void callViewRequestSEO() {
        seopage = "viewRequestSEO.xhtml";
    }

    public void callViewReturnSEO() {
        seopage = "viewReturnSEO.xhtml";
    }

    public void callViewRequestSecretary() {
        navigationpages = "viewRequestSecretary.xhtml";
    }

    public void callViewReturnSecretary() {
        navigationpages = "viewReturnSecretary.xhtml";
    }

    public void callViewRequestHR() {
        hrpage = "viewRequestHR.xhtml";
    }

    public void callViewReturnHR() {
        hrpage = "viewReturnHR.xhtml";
    }

//    public void callViewRequisitionHR() {
//        hrpage = "viewRequisitionHR.xhtml";
//    }
    public void callViewRequestDAF() {
        dafpage = "viewRequestDAF.xhtml";
    }

    public void callViewReturnDAF() {
        dafpage = "viewReturnDAF.xhtml";
    }

    public void callViewRequisitionDAF() {
        dafpage = "viewRequisitionDAF.xhtml";
    }

    public void allApprovedGoodRequisiDaf() {
        listeAllapprovedGoodRequiDaf = new RequisitionCartDao().allApprovedGoodRequiDaf();
        dafpage = "approvedGoodRequiDaf.xhtml";
    }

    public void callViewRequisitionServiceDAF() {
//        Employee e=ed.retrieveUsername(logedInusername);
        listedePendingDafServiceRequi = new RequisitionServiceCartDao().getPendingRequisitionServiceDaf();
        dafpage = "viewRequisitionServiceDAF.xhtml";
    }

    public void allApprovedServiceRequiDaf() {
        listeAllapprovedServiceRequiDaf = new RequisitionServiceCartDao().allApproveServiceRequiDaf();
        dafpage = "approvedServiceRequiDaf.xhtml";
    }

    public void callHRReturn() {
        hrpage = "hrreturn.xhtml";
    }

    public void callHRRequest() {
        hrpage = "hrrequest.xhtml";
    }

    public void callHRRequisition() {
        hrpage = "newRequisitionForm.xhtml";
    }

    public void showmyRequisition() {
        hrpage = "hrrequisition.xhtml";
    }

    public void showCommentedRequisition() {
        hrpage = "commentedRequisitionHR.xhtml";
    }

    public void callviewPendingServiceRequi() {
//     Employee e=ed.retrieveUsername(logedInusername);
        listedeRequisitionServiceAccordingHRApprove = new RequisitionServiceCartDao().getRequisitionServiceAccordingHRApprove();
        hrpage = "viewServiceRequisitionHR.xhtml";
    }

    public void callViewEmployeeHRList() {
        hrpage = "employeeViewHR.xhtml";
    }

    public void hrrapport() {
        hrpage = "rapportForm.xhtml";
    }

    public void callConfirmServiceRequisition() {
        hrpage = "serviceRequisitionRecord.xhtml";
    }

    public void callPendingGoodrequisition() {
        hrpage = "pendingGoodrequisition.xhtml";
    }

    public void callApprovedGoodRequisition() {
//        fetchApprovedGoodRequisition();
        hrpage = "approvedGoodRequisition.xhtml";
    }

    public void callRecordGood() {
        hrpage = "recordGoodList.xhtml";
    }

    public void callChdeptreturn() {
        deptpage = "viewReturnChefDep.xhtml";
    }

    public void callChdeptrequest() {
        Employee e = ed.retrieveUsername(logedInusername);
        listedeRequestDept = new RequestCartDao().getRequestAccordingDepartment(e.getDepartment().getDeptCode());
        deptpage = "viewRequestChefDep_1.xhtml";
    }

    public void callChdeptrequisition() {
        Employee e = ed.retrieveUsername(logedInusername);
        listedeRequisitionGoodDept = new RequisitionCartDao().getRequisitionCartAccordDept(e.getDepartment().getDeptCode());
        deptpage = "viewRequisitionChefDep.xhtml";

    }

    public void allApprovedRequiGoodDept() {
        Employee e = ed.retrieveUsername(logedInusername);
        listeAllapprovedRequiGood = new RequisitionCartDao().allApprovedGoodRequiDept(e.getDepartment().getDeptCode());
        deptpage = "approvedGoodRequiDept.xhtml";

    }

    public void allApprovedServiceRequiDept() {
        Employee e = ed.retrieveUsername(logedInusername);
        listeAllapprovedServiceDept = new RequisitionServiceCartDao().allApprovedServiceRequiDept(e.getDepartment().getDeptCode());
        deptpage = "approvedServiceRequiDept.xhtml";
    }

    public void callChdeptrequisitionService() {
        Employee e = ed.retrieveUsername(logedInusername);
        listedeRequisitionServiceDept = new RequisitionServiceCartDao().getPendingDeptServiceRequi(e.getDepartment().getDeptCode());
        deptpage = "viewRequisitionServiceChefDept.xhtml";

    }

    public void callStaffrequest() {
        navigationpages = "staffrequest.xhtml";
    }

    public void callStaffreturn() {
        navigationpages = "staffreturn.xhtml";
    }

    public void callStaffrequisition() {
        navigationpages = "staffrequisition.xhtml";
    }

    public void callAddGood() {
        hrpage = "addGood.xhtml";

    }

    public void callViewReturn() {
        staffpage = "newReturnForm.xhtml";
    }

    public void callPendingReturn() {
        Employee e = ed.retrieveUsername(employee.getUsername());
        listeofPendingReturn = new ReturnTableDao().getPendingReturns(e.getID());
        staffpage = "pendingReturn.xhtml";
    }

    public void callChangePasswordStaff() {
        staffpage = "credentialForm.xhtml";
    }

    public void callChangePasswordHr() {
        hrpage = "credentialForm.xhtml";
    }

    public void callChangePasswordDirdept() {
        deptpage = "credentialForm.xhtml";
    }

    public void callChangePasswordDaf() {
        dafpage = "credentialForm.xhtml";
    }

    public void callChangePasswordseo() {
        seopage = "credentialForm.xhtml";
    }

    public void callApproveReturn() {
//       Employee empl=ed.retrieveUsername(logedInusername);

        Employee e = ed.retrieveUsername(employee.getUsername());
        listeofApprovedReturn = new ReturnTableDao().getApprovedReturns(e.getID());
        staffpage = "returnTableForm.xhtml";
    }

    public void allApprovedReturns() {
        hrpage = "allapprovedReturnHR.xhtml";
    }

    public void callViewHRstore() {
        hrpage = "hrviewStock.xhtml";
    }

    public void callViewApplicantStore() {
        navigationpages = "applicantStore.xhtml";
    }

    public void callAddNewDep() {
        navigationpages = "addNewDepartment.xhtml";

    }

    public void callAdminForm() {
        navigationpages = "adminForm.xhtml";
    }

    public void callViewEmployeeAdmin() {
        Employee e = ed.retrieveUsername(logedInusername);
        allEmployeebyDepartment = new EmployeeDao().allempbyDept(e.getDepartment().getDeptCode());
        deptpage = "employeeAccordingDepartment.xhtml";
    }

    public void callEmployeeViewAdmin() {
        navigationpages = "employeeViewAdmin.xhtml";
    }

    ///////////////////////////////////////////////////
//    END NAVIGATIONS
    ///////////////////////////////////////////////////
//    public String login(Employee ee) {
//        e = ed.ConfirmLogin(e.getUsername(), e.getPassword());
//        if (e.getTitle().equals("Admin")) {
//            return "applicantForm.xhtml";
//        } else if (e.getTitle().equals("Applicant")) {
//            return "applicantForm.xhtml";
//        } else {
//            return "Wrong";
//        }
//
//    }
    public String goUpdateEmployee(String id) {

        return "updateEmployeeInfo.xhtml";
    }
    private String ren;

    public String getRen() {
        return ren;
    }

    public void setReno(String ren) {
        this.ren = ren;
    }

    public void takeRequisitionCartNO(String reno) {
        this.ren = reno;
        reno = "ListeRequisitionGoodHR.xhtml";
        hrpage = reno;
//       return hrpage;

    }
    public String rno;

    public String getRno() {
        return rno;
    }

    public void setRno(String rno) {
        this.rno = rno;
    }

    public void takeRequiServID(String reNumb) {
        this.rco = reNumb;
        reNumb = "ApproveGoodRecord.xhtml";
        hrpage = reNumb;
    }
    public String rco;

    public String getRco() {
        return rco;
    }

    public void setRco(String rco) {
        this.rco = rco;
    }

    public List<RequestCart> fetchAllpendingRequest(String t) {
        return new RequestCartDao().getallPendingRequest(t);
    }

    public void takeRequestCartNo(String recode) {
        this.rco = recode;
        recode = "ListeofRequestApplicant.xhtml";
        staffpage = recode;
    }

    public List<RequestCartList> takeAllrequestToList(String rqcode) {
        return new RequestCartListDao().getAllrequestCARTID(rqcode);

    }
    private String tkReturn;

    public String getTkReturn() {
        return tkReturn;
    }

    public void setTkReturn(String tkReturn) {
        this.tkReturn = tkReturn;
    }

    public void takeMeToReturnRecord(String ret) {
        this.tkReturn = ret;
        ret = "returnTableForm.xhtml";
        staffpage = ret;
    }

    public void takeAllRetturns(ReturnTable rt) {
        this.returntable = rt;
    }

    public String takeAllRequestcartlist(RequestCartList rq) {
        this.requestcartList = rq;

        return "returnTableForm.xhtml";
    }

    public void takeAllRequestcartlist1(RequestCartList rt) {
        this.requestcartList = rt;
    }

    public List<GoodList> fetchAllConfirmedGoodList() {
        return new GoodListDao().getAllGoodListInfoBasedRequeCode(rco);
    }

    public void takeRequiServlistinfo(RequisitionServiceCartList in) {
        this.requiservicecartlist = in;
    }

    public void takeRequestCartCode(RequestCartList reList) {
        this.requestcartList = reList;
    }

    public String takeRequestCartTable(RequestCart recar) {
        this.requestcart = recar;
        return "ListofRequestHR.xhtml";
    }

    public void recordGoodsReturn() {
        try {
            RequestCartList rlist = new RequestCartListDao().getRequestCartListCode(requestcartList.getCartID());
            returntable.setRequestcartlist(rlist);
            returntable.setReturndecision("pending");

            if (returntable.getQuantityReturned() <= rlist.getQuantityreceived()) {
                new ReturnTableDao().create(returntable);
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Return action done"));
            } else {
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("You cant return quantity greater that what you have"));
            }

//            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Return action done"));
        } catch (Exception e) {
        }
    }
// public void recordGoodsReturn1() {
//        try {
//            RequestCartList rlist = new RequestCartListDao().getRequestCartListCode(requestcartList.getCartID());
//            returntable.setRequestcartlist(rlist);
//            returntable.setReturndecision("pending");
//            new ReturnTableDao().create(returntable);
//
//            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Return action done"));
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }

    public void recordStockRequestCarts() {
        try {

            Employee em = new EmployeeDao().retrieveUsername(logedInusername);
            requestcart.setEmployee(em);
            requestcart.setRequestDate(new Date().toString());
            requestcart.setRequestDateMade(new Date());

            requestcart.setDepartmentApproval(deptDecision);
            requestcart.setLogisticApproval(logisticDecision);
            requestcart.setDeptComment(null);
            requestcart.setRequestStatus(requestSta);
            requestcart.setSeoApproval(seoDecision);
            requestcart.setAppliComment(null);

            new RequestCartDao().create(requestcart);

            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(requestcart.getRequestCode() + " submitted"));
//            Good g = new GoodDao().getGoodCode(good.getGoodcode());
            for (RequestCartList re : listedeCart) {
                re.setSta("pending");
//                RequestCart rc = new RequestCartDao().geRequestCartCode(requestcart.getRequestCode());
                re.setRequestcart(requestcart);
//                re.setGood(g);

//                re.setGood(g);
                new RequestCartListDao().create(re);
//listedePendingRequest=new RequestCartDao().getallPendingRequest("pending");

            }

            listedeCart = new ArrayList<>();
            requestcartList = new RequestCartList();

//            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Request " + requestCode() + " SENT"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

//    public void saveNewStockReturn() {
//        try {
//            
//            returncart.setReturnDate(new Date());
//            returncart.setDepartmentApproval(deptDecision);
//            returncart.setLogisticApproval(logisticDecision);
//            new ReturnCartDao().create(returncart);
//            
//            returncartlist.setReturnUUID(UUID.randomUUID().toString());
//            RequestCartList rql = (RequestCartList) new RequestCartListDao().getRequestByGoodCodel(requestcartList.getGood().getGoodcode());
//            
//            returncartlist.setRequestcartlist(rql);
//            new ReturnCartListDao().create(returncartlist);
//            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(returncartlist.getReturnUUID() + " submitted"));
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
    public void saveNewRequisition() {
        try {

            Employee e = new EmployeeDao().retrieveUsername(logedInusername);
            requisitioncart.setEmployee(e);
            requisitioncart.setRequisitionDate(new Date());

            requisitioncart.setDepartmentApproval(deptDecision);
            requisitioncart.setDafApproval(dafDecision);

            requisitioncart.setSeoApproval(seoDecision);
            requisitioncart.setRequisitionLastDecision("pending");

            new RequisitionCartDao().create(requisitioncart);

            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(requisitioncart.getRequisitionNum() + " well sent"));

            for (GoodList r : listeDeGood) {

//                r.setRequisitionItemNO(UUID.randomUUID().toString());
//                RequisitionCart rc = new RequisitionCartDao().geRequiCartCode(requisitioncart.getRequisitionNum());
                r.setGoodNo(UUID.randomUUID().toString());
                r.setSta(false);
                r.setPurchaseStatus("pending");
                r.setTotalPrice(r.getQuantity() * r.getUnitPrice());
                r.setRequisitioncart(requisitioncart);

//                goodinstore.setGoId(r.getGoodNo());
//                
//                new GoodinstoreDao().create(goodinstore);
//                Goodinstore gs=new GoodinstoreDao().getonegoodid(goodinstore.getGoId());
//                r.setGoodinstore(gs);
//                Good g = new GoodDao().getGoodCode(good.getGoodcode());
//                r.setGood(g);
                new GoodListDao().create(r);

            }
            listeDeGood = new ArrayList<>();
            goodlist = new GoodList();
            requisitioncart = new RequisitionCart();
            fetchPendingGoodRequisition();
//            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Request " + requestCode() + " SENT"));
            listedeRequisitionGoodHR = new RequisitionCartDao().allRequisitionCart();
//            recaList = new RequestCartDao().allrequestCart();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void saveServices() {
        try {

            if (requiservicecartlist.isBl()) {
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(" Already done "));
            } else {
                RequisitionServiceCart r = new RequisitionServiceCartDao().getCode(requiservicecartlist.getRequiservicecart().getRequiServNum());
//                RequisitionServiceCartList rlist=new RequisitionServiceCartListDao().getRequiServNo(requiservicecartlist.getRequisitionItemNO());
                requiservicecartlist.setTotalPrice(requiservicecartlist.getQuantity() * requiservicecartlist.getUnitPrice());
                requiservicecartlist.setBl(true);
                requiservicecartlist.setPurchaseStatus("purchased");

                new RequisitionServiceCartListDao().update(requiservicecartlist);
                r.setDeliveryDate(new Date());
                r.setRequisitionLastDecision("delivered");
                new RequisitionServiceCartDao().update(r);

                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(requiservicecartlist.getServicereName() + " submitted to " + requiservicecartlist.getRequiservicecart().getEmployee().getFname()));
                fetchAllRequisitionService();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void confirmGoodListPurchase() {
        try {
            if (goodlist.isSta()) {
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(" Already Purchased "));
            } else {
                RequisitionCart rcart = new RequisitionCartDao().geRequiCartCode(goodlist.getRequisitioncart().getRequisitionNum());
                Good gg = new GoodDao().getGoodCode(goodlist.getGood().getGoodcode());
//                Goodinstore gins=new GoodinstoreDao().getonegoodid(goodlist.getGoodinstore().getGoId());
                goodlist.setTotalPrice(goodlist.getQuantity() * goodlist.getUnitPrice());
                goodlist.setSta(true);
                goodlist.setPurchaseStatus("purchased");

                gg.setQuantity(goodlist.getGood().getQuantity() + goodlist.getQuantity());

                new GoodDao().update(gg);
                new GoodListDao().update(goodlist);

                rcart.setRequisitionLastDecision("delivered");
                new RequisitionCartDao().update(rcart);

                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(goodlist.getGoodNo() + " recorded"));

                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(goodlist.getGood().getGoodName() + " updated"));
                new GoodDao().allExistingGood();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void saveNewServiceRequisition() {
        try {

            Employee em = new EmployeeDao().retrieveUsername(logedInusername);
            requiservicecart.setEmployee(em);
            requiservicecart.setRequisitionDate(new Date());

            requiservicecart.setDepartmentApproval(deptDecision);
            requiservicecart.setLogisticApproval(logisticDecision);
            requiservicecart.setDafApproval(dafDecision);
            requiservicecart.setSeoApproval(seoDecision);
            requiservicecart.setRequisitionLastDecision("pending");
            requiservicecart.setDeptComment(null);
            requiservicecart.setAppliComment(null);
//            requiservicecartlist.setBl(false);

            new RequisitionServiceCartDao().create(requiservicecart);

            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(requiservicecart.getRequiServNum() + " well sent"));

            for (RequisitionServiceCartList r : listedeservice) {

                r.setRequisitionItemNO(UUID.randomUUID().toString());
                r.setBl(false);
                r.setPurchaseStatus("pending");
                r.setTotalPrice(r.getQuantity() * r.getUnitPrice());

//                RequisitionCart rc = new RequisitionCartDao().geRequiCartCode(requisitioncart.getRequisitionNum());
                r.setRequiservicecart(requiservicecart);
//                Good g = new GoodDao().getGoodCode(good.getGoodcode());

//                r.setGood(g);
                new RequisitionServiceCartListDao().create(r);

            }
            listedeservice = new ArrayList<>();
            requiservicecartlist = new RequisitionServiceCartList();
            requiservicecart = new RequisitionServiceCart();
            Employee e = ed.retrieveUsername(logedInusername);

            listeofPendingServiceRequisitionApplicant = new RequisitionServiceCartDao().getpendingRequisitionbyApplicant(e.getID());
//            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Request " + requestCode() + " SENT"));
//            listedeRequisitionGoodHR = new RequisitionCartDao().allRequisitionCart();
//            recaList = new RequestCartDao().allrequestCart();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void createRequestInfo() {
        try {
            Employee emplo = new EmployeeDao().getEmpId("mhc5");
            requestcart.setRequestDate(new Date().toString());
            requestcart.setEmployee(emplo);
            requestcart.setDepartmentApproval(deptDecision);
            requestcart.setLogisticApproval(logisticDecision);
            requestcart.setDeptComment("-");
            requestcart.setRequestStatus(requestSta);
            requestcart.setSeoApproval(seoDecision);

            new RequestCartDao().create(requestcart);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("WELL DONE.Go next"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    ////////////////////////////////////////////////////////////////////////////////////////////
    public void createRequestInfo1() {
        try {
            Employee emplo = new EmployeeDao().getEmpId("mhc5");
            requestcart.setRequestDate(new Date().toString());
            requestcart.setEmployee(emplo);
            requestcart.setDepartmentApproval(deptDecision);
            requestcart.setLogisticApproval(logisticDecision);
            requestcart.setDeptComment("-");
            requestcart.setRequestStatus(requestSta);
            requestcart.setSeoApproval(seoDecision);

            new RequestCartDao().create(requestcart);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("WELL DONE.Go next"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void editRequisitionHR() {

        try {
            RequisitionCart rq = new RequisitionCartDao().geRequiCartCode(goodlist.getRequisitioncart().getRequisitionNum());
//            rq.setDeptComment(null);
            goodlist.setTotalPrice(goodlist.getUnitPrice() * goodlist.getQuantity());
            rq.setAppliComment("commented");
            new RequisitionCartDao().update(rq);

            new GoodListDao().update(goodlist);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(goodlist.getGoodNo() + " edited"));
            goodlist = new GoodList();
            Employee e = ed.retrieveUsername(logedInusername);
            listedeCommentedRequisitionGoodHR = new RequisitionCartDao().getCommentedApplicant(e.getID());

        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage());
        }
    }

    public void editServiceRequiList() {
        try {
            RequisitionServiceCart rs = new RequisitionServiceCartDao().getIDServ(requiservicecartlist.getRequiservicecart().getRequiServNum());
            requiservicecartlist.setTotalPrice(requiservicecartlist.getQuantity() * requiservicecartlist.getUnitPrice());
            rs.setAppliComment("commented");
            new RequisitionServiceCartDao().update(rs);
            new RequisitionServiceCartListDao().update(requiservicecartlist);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(requiservicecartlist.getRequisitionItemNO() + " edited"));
            Employee e = ed.retrieveUsername(logedInusername);
            listeofCommentedServiceRequisitionApplicant = new RequisitionServiceCartDao().getcommentedServrequis(e.getID());
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(e.getMessage()));
        }
    }

    public String confirmPasswordChange(String emplo) {

        try {
            Employee e = ed.retrieveUsername(logedInusername);
            if (e.getPassword().equals(currentPassword)) {
                if (newPassword.equals(comparePassword)) {
                    e.setPassword(newPassword);
                    new EmployeeDao().update(e);
                    FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Passord well changed to: " + e.getPassword()));

                } else {

                    FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN, "new password and new repeated password dont match", ""));
                }
            } else {
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN, "incorrect password", ""));

            }

        } catch (Exception e) {
            e.printStackTrace();

        }
        return emplo;
    }

    public void removefromList(GoodList rqlist) {
        this.goodlist = rqlist;
        try {
            new GoodListDao().delete(rqlist);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(" removed from list"));
//             requisitioncartlist=new GoodList();
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage());
        }
    }

    public String changeActionButton(Employee v) {
        if ("Active".equals(v.getStatus())) {
            action = "Deactivate";
            return action;
        } else {
            action = "Activate";
            return action;
        }

    }

    public void editStatus(Employee ve) {
        if ("Active".equals(ve.getStatus())) {
            ve.setStatus("Deactivated");
        } else {
            ve.setStatus("Active");
        }
        new EmployeeDao().update(ve);
    }

    public String manageDeptDeci(RequestCart rq) {
        if ("Verified".equals(rq.getDepartmentApproval())) {
            action = "Confirmed";
            return action;
        } else {
            action = "Confirm";
            return action;
        }
    }

    public void changeDeptDeci(RequestCart rqcart) {
        if ("pending".equals(rqcart.getDepartmentApproval())) {
            rqcart.setDepartmentApproval("Verified");
        }

        new RequestCartDao().update(rqcart);

//recaList=new RequestCartDao().allrequestCart();
    }

    public void approveRequestDepartment(RequestCart rc) {
//        if(rc.getDeptComment()==null){
        if ("pending".equals(rc.getDepartmentApproval())) {
            rc.setDepartmentApproval("verified");
            rc.setDeptConfirDate(new Date());
//            Employee e=new EmployeeDao().getEmpId(requestcart.getEmployee().getFname()+" "+requestcart.getEmployee().getLname());
            Employee emp = new EmployeeDao().retrieveIdbyUsername(logedInusername);
            rc.setDeptApprovalName(emp.getFname() + " " + emp.getLname());

//            rc.setDeptApprovalName(logedInusername);
            new RequestCartDao().update(rc);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(rc.getRequestCode() + " is verified"));
            Employee e = ed.retrieveUsername(logedInusername);
            listedeRequestDept = new RequestCartDao().getRequestAccordingDepartment(e.getDepartment().getDeptCode());

        } else {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(rc.getRequestCode() + " is already verified"));

        }
//        }
//        else{
//             FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(rc.getRequestCode() + " Commented.Wait the applicant"));
//
//        
//        }
//       

    }

    public void deptRequisitionApproval(RequisitionCart rq) {
        if ("pending".equals(rq.getDepartmentApproval())) {
//            if (rq.getDeptComment()!=null || rq.getAppliComment().equals("commented")) {
//            if ("commented".equals(rq.getAppliComment())) {
            Employee e = ed.retrieveUsername(logedInusername);
            rq.setDeptApprovalName(e.getFname() + " " + e.getLname());
            rq.setDepartmentApproval("verified");
            rq.setDeptconfDate(new Date());
            new RequisitionCartDao().update(rq);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(rq.getRequisitionNum() + " verified"));
            listedeRequisitionGoodDept = new RequisitionCartDao().getRequisitionCartAccordDept(e.getDepartment().getDeptCode());
        } //            else {
        //                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(rq.getRequisitionNum() + " Not yet corrected"));
        //            }
        //        } 
        else {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(rq.getRequisitionNum() + " already verified"));
        }

    }

    public void deptRequisitionServiceApproval(RequisitionServiceCart rq) {
        if ("pending".equals(rq.getDepartmentApproval())) {
            Employee e = ed.retrieveUsername(logedInusername);
            rq.setDeptApprovalName(e.getFname() + " " + e.getLname());
            rq.setDepartmentApproval("verified");
            new RequisitionServiceCartDao().update(rq);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(rq.getRequiServNum() + " verified"));

            listedeRequisitionServiceDept = new RequisitionServiceCartDao().getPendingDeptServiceRequi(e.getDepartment().getDeptCode());
        } else {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(rq.getRequiServNum() + " already verified"));
        }

    }

    public void hrRequisitionServiceApproval(RequisitionServiceCart rq) {
        if ("pending".equals(rq.getLogisticApproval())) {
            Employee e = ed.retrieveUsername(logedInusername);
            rq.setLogisticApprovalName(e.getFname() + " " + e.getLname());
            rq.setLogisticApproval("verified");
            new RequisitionServiceCartDao().update(rq);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(rq.getRequiServNum() + " verified"));
            listedeRequisitionServiceAccordingHRApprove = new RequisitionServiceCartDao().getRequisitionServiceAccordingHRApprove();
        } else {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(rq.getRequiServNum() + " already verified"));
        }

    }

    public void seoServiceRequisitionApproval(RequisitionServiceCart rq) {
        try {
            if ("pending".equals(rq.getSeoApproval())) {
                Employee e = ed.retrieveUsername(logedInusername);
                rq.setSeoApprovalName(e.getFname() + " " + e.getLname());
                rq.setSeoApproval("verified");
                rq.setRequisitionLastDecision("approved");
                new RequisitionServiceCartDao().update(rq);
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(rq.getRequiServNum() + " verified"));
                listedePendingServiceSEOrequisition = new RequisitionServiceCartDao().getPendingServiceRequisitionSEO("verified", "verified", "verified", "pending");
            } else {
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(rq.getRequiServNum() + " already verified"));

            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void dafRequisitionApproval(RequisitionCart rd) {
        try {

            if ("pending".equals(rd.getDafApproval())) {
                Employee e = ed.retrieveUsername(logedInusername);
                rd.setSeoApprovalName(e.getFname() + " " + e.getLname());
                rd.setDafApproval("verified");
                rd.setDafconfDate(new Date());
                new RequisitionCartDao().update(rd);
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(rd.getRequisitionNum() + " verified"));
                listedePendingDafrequisition = new RequisitionCartDao().getPendingRequisitionDaf("pending", "verified");
            } else {
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(rd.getRequisitionNum() + " already verified"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void makeCommentDepartmentRequisition(RequisitionCart r) {

        if ("verified".equals(r.getDepartmentApproval())) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("cant comment.It is allready verified"));
        } else {
            r.setAppliComment(null);

            new RequisitionCartDao().update(r);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(r.getRequisitionNum() + " commented"));
        }
    }

    public void deptCommentRequest(RequestCart rq) {
        if ("pending".equals(rq.getDepartmentApproval())) {
            rq.setAppliComment(null);
            new RequestCartDao().update(rq);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(rq.getRequestCode() + " commented"));
        } else {
            if ("verified".equals(rq.getDepartmentApproval())) {
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(rq.getRequestCode() + " verified already.You cant comment"));
            }

        }
    }

    public void takeRequisitionServiceCart(RequisitionServiceCart rt) {
        this.requiservicecart = rt;
    }

    public void makeCommentDepartmentRequisitionService(RequisitionServiceCart r) {

        if ("verified".equals(r.getDepartmentApproval())) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("cant comment.It is allready verified"));
        } else {
            r.setAppliComment(null);
            new RequisitionServiceCartDao().update(r);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(r.getRequiServNum() + " commented"));
        }
    }

    public void makeCommentDafRequisitionService(RequisitionServiceCart r) {

        if ("verified".equals(r.getDafApproval())) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("cant comment.It is allready verified"));
        } else {

            new RequisitionServiceCartDao().update(r);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(r.getRequiServNum() + " commented"));
        }
    }

    public void dafRequisitionServiceApproval(RequisitionServiceCart rq) {
        if ("pending".equals(rq.getDafApproval())) {
            Employee e = ed.retrieveUsername(logedInusername);
            rq.setDafApprovalName(e.getFname() + " " + e.getLname());
            rq.setDafApproval("verified");
            new RequisitionServiceCartDao().update(rq);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(rq.getRequiServNum() + " verified"));
            listedePendingDafServiceRequi = new RequisitionServiceCartDao().getPendingRequisitionServiceDaf();
        } else {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(rq.getRequiServNum() + " already verified"));
        }

    }

    public void seoRequisitionApproval(RequisitionCart rq) {
        if ("pending".equals(rq.getSeoApproval())) {

            Employee e = ed.retrieveUsername(logedInusername);
            rq.setSeoApprovalName(e.getFname() + " " + e.getLname());
            rq.setSeoApproval("verified");
            rq.setRequisitionLastDecision("Approved");
            rq.setSeoconfDate(new Date());
            new RequisitionCartDao().update(rq);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(rq.getRequisitionNum() + " verified"));
            listedePendingSEOrequisition = new RequisitionCartDao().getPendingRequisitionSEO("verified", "verified", "pending");
        } else {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(rq.getRequisitionNum() + " already verified"));
        }

    }

//    public void changeLogisticDeci(RequestCart rqcart) {
//        try {
//            Good gd = new Good();
//            RequestCartList rql = new RequestCartList();
//            RequestCart rcart = new RequestCartDao().geRequestCartCode(requestcart.getRequestCode());
//            Good g = new GoodDao().getGoodCode(good.getGoodcode());
//
//            List<RequestCartList> rlist = new RequestCartListDao().getCartIdRequestCodeGoodCode(requestcartList.getCartID(), good.getGoodcode(), requestcart.getRequestCode());
//
//            for (RequestCartList rqclist : rlist) {
//
//                if (rqclist.getQuantityrequested() <= rqclist.getGood().getQuantity()) {
//
//                    Double dd = rqclist.getGood().getQuantity() - rqclist.getQuantityrequested();
//
//                    rqclist.setQuantityreceived(rqclist.getQuantityrequested());
//                    g.setQuantity(dd);
//
//                    rcart.setLogisticApproval("approved");
//                    new RequestCartListDao().update(rqclist);
//                    new RequestCartDao().update(rcart);
//                    new GoodDao().update(g);
//
//                    FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(""));
//                } else {
//                    FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "REQUEST CANCELLED", ""));
//                    rcart.setLogisticApproval("CANCELLED");
//                    new RequestCartDao().update(rcart);
//                }
//
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public String getDeptDecision() {
        return deptDecision;
    }

    public void setDeptDecision(String deptDecision) {
        this.deptDecision = deptDecision;
    }

    public List<RequestCartList> getListedeCart() {
        return listedeCart;
    }

    public void setListedeCart(List<RequestCartList> listedeCart) {
        this.listedeCart = listedeCart;
    }

    public String getLogisticDecision() {
        return logisticDecision;
    }

    public void setLogisticDecision(String logisticDecision) {
        this.logisticDecision = logisticDecision;
    }

    public String getDafDecision() {
        return dafDecision;
    }

    public void setDafDecision(String dafDecision) {
        this.dafDecision = dafDecision;
    }

    public String getSeoDecision() {
        return seoDecision;
    }

    public void setSeoDecision(String seoDecision) {
        this.seoDecision = seoDecision;
    }

    public EmployeeDao getEd() {
        return ed;
    }

    public void setEd(EmployeeDao ed) {
        this.ed = ed;
    }

//    public void addItemsList() {
//        /listeRequisition.add(requisitioncartlist);
//        for(GoodList r: l/isteRequisition){
//            System.out.println(r.getSupplierName());
//        }
//        
////        requisitioncartlist= new GoodList();
//    }
//    public void addReturnItemsList() {
//        requestcartList = new RequestCartListDao().getRequestCartListCode(goodCode);
//        re.setRequestcartlist(requestcartList);
//        listedeRetour.add(re);
////        returncartlist=new ReturnCartList();
//    }
    public void cancelReturnStaff(ReturnTable rt) {
        this.returntable = rt;
        try {
            if (rt.getReturndecision().equals("approved")) {
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("can't cancel " + returntable.getReturnCode() + " "));
            } else {
                rt.setReturndecision("cancelled");
                new ReturnTableDao().update(rt);
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(returntable.getReturnCode() + " well cancelled "));
                Employee e = ed.retrieveUsername(logedInusername);
                listeofPendingReturn = new ReturnTableDao().getPendingReturns(e.getID());
            }
        } catch (Exception e) {
        }
    }

    public void cancelRequestStaff(RequestCart rc) {
        this.requestcart = rc;
        try {
//            if
//                    ("pending".equals(requestcart.getDepartmentApproval())) {
            rc.setRequestStatus("cancelled");
            new RequestCartDao().update(rc);

            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(" well cancelled"));
            Employee em = ed.retrieveUsername(employee.getUsername());
            listedeRequestAccordingApplicant = new RequestCartDao().getRecordApplicant(em.getID(), "pending");
            listeApprovedRequestApplicant = new RequestCartDao().getallApprovedRequest(em.getID());
            listedeCommentedRequestApplicant = new RequestCartDao().getCommentedRequestApplicant(em.getID());
//                 listedeRequestAccordingApplicant = new RequestCartDao().getRecordApplicant(em.getID(), "pending");  
//            } else {
//                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("can't cancel " + requestcart.getRequestCode() + " "));
//            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void cancelGoodRequisition(RequisitionCart rg) {
        this.requisitioncart = rg;
        try {
            if ("pending".equals(requisitioncart.getDepartmentApproval())) {
                rg.setRequisitionLastDecision("cancelled");
                new RequisitionCartDao().update(rg);
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(" well cancelled"));
                Employee e = ed.retrieveUsername(logedInusername);
                listedeCommentedRequisitionGoodHR = new RequisitionCartDao().getCommentedApplicant(e.getID());
                fetchPendingGoodRequisition();
            } else {
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("can't cancel " + requisitioncart.getRequisitionNum() + " because it has been approved by your supervisors"));
            }
        } catch (Exception e) {
        }
    }

    public void cancelServiceRequiStaff(RequisitionServiceCart rc) {
        this.requiservicecart = rc;
        try {
            if ("pending".equals(requiservicecart.getDepartmentApproval())) {
                rc.setRequisitionLastDecision("cancelled");
                new RequisitionServiceCartDao().update(rc);

                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(" well cancelled"));
                Employee e = ed.retrieveUsername(logedInusername);

                listeofPendingServiceRequisitionApplicant = new RequisitionServiceCartDao().getpendingRequisitionbyApplicant(e.getID());

                listeofCommentedServiceRequisitionApplicant = new RequisitionServiceCartDao().getcommentedServrequis(e.getID());

            } else {
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("can't cancel " + requiservicecart.getRequiServNum() + " because it has been approved by your supervisors"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addReturnItemsList() {

//        RequestCartList r=new RequestCartListDao().getRequestCartListCode(requestcartList.getCartID());
//        requestcartList.setCartID(requestcartList.getCartID());
//        returncartlist.setReturncart(returncart);
        RequestCartList r = new RequestCartListDao().getRequestCartListCode(requestcartList.getCartID());
//        Good gd=new GoodDao().getGoodCode(good.getGoodcode());
        returncartlist.setRequestcartlist(r);
        listedeRetour.add(returncartlist);
//        new ReturnCartDao().create(returncart);
//        for(ReturnCartList x: listedeRetour){
//            returncartlist.setRequestcartlist(requestcartList);
//            returncartlist.setReturnUUID(UUID.randomUUID().toString());
//            System.out.println(requestcartList.getCartID());
//            RequestCartList r = new RequestCartListDao().getRequestCartListCode(requestcartList.getCartID());
//            UpdateStock(r.getGood().getGoodcode(), returncartlist.getQuantityreturned());
//            returncartlist.setReturncart(returncart);
//            new ReturnCartListDao().create(returncartlist);
//        }
        returncartlist = new ReturnCartList();
    }

    public void addRequisitionItemsCart() {
        Good gd = new GoodDao().getGoodCode(good.getGoodcode());
//        requisitioncartlist.setGood(g);
        goodlist.setGood(gd);
        listeDeGood.add(goodlist);
        goodlist = new GoodList();
    }

    public void addRequisitionServiceCart() {

        listedeservice.add(requiservicecartlist);
        requiservicecartlist = new RequisitionServiceCartList();
    }

    public void submitReturn() {
        try {
            returncart.setReturnDate(new Date());
            returncart.setDepartmentApproval(deptDecision);
            returncart.setLogisticApproval(logisticDecision);
            returncart.setReturnDecision("pending");

            new ReturnCartDao().create(returncart);

            for (ReturnCartList x : listedeRetour) {
                x.setReturnUUID(UUID.randomUUID().toString());
                x.setReturncart(returncart);

                new ReturnCartListDao().create(x);

            }
            listedeRetour = new ArrayList<>();
            returncartlist = new ReturnCartList();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    private void UpdateStock(String goodCode, int returnedQty) {
        Good g = new GoodDao().getGoodCode(goodCode);
        g.setQuantity(g.getQuantity() + returnedQty);
        new GoodDao().update(g);
    }

//    public void updateListedeGood() {
//
//        listedeGood.remove(listedeGood.indexOf(good));
//    }
//   public String goodCode;
//   public String getGoodCode(){
//       return goodCode;
//   }
//   public void setGoodCode(String goodCode){
//       this.goodCode = goodCode;
//   }
    public void addItemsToCartWizard() {

//        requestcartList.setCartID(takeGoodCode);
        Good gd = new GoodDao().getGoodCode(good.getGoodcode());

        requestcartList.setGood(gd);
        requestcartList.setQuantityreceived(0.0);
        listedeCart.add(requestcartList);

        requestcartList = new RequestCartList();
        for (Iterator<RequestCartList> iterator = listedeCart.iterator(); iterator.hasNext();) {
            RequestCartList r = iterator.next();
            if (r.equals(requestcartList)) {
                iterator.remove();
            }

        }
        // good=new Good();
    }

//    public void addItemsRequesttoCart() {
//        listedeCart.add(requestcartList);
//        requestcartList = new RequestCartList();
//    }
//    public void SubmitList() {
//        try {
//            for (RequisitionCart re : this.addCart) {
//                reqDao.create(re);
//            }
//        } catch (Exception e) {
//        }
//    }
    public void addEmployeeLIst() {
        empList.add(employee);
        employee = new Employee();
    }

    public void saveEmployee() {

        Employee emp = ed.getEmpId(employee.getID());
        if (emp == null) {

            try {
//                Department deptTouse = deptdao.getDeptID(department.getDeptCode());
                department = deptdao.getDeptID(department.getDeptCode());
                String d = department.getDeptCode();
                employee.setDepartment(department);
                employee.setStatus("Active");

//                List<Employee> checkdirdept = ed.getRoleListWithDept(employee.getServeAs(), department.getDeptCode());
                List<Employee> empl = ed.getRoleList(employee.getServeAs());
                for (Employee emplo : empl) {
                    if ("hr".equals(emplo.getServeAs())) {
                        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN, "Only on hr allowed on a system", ""));
                    } else if ("daf".equals(emplo.getServeAs())) {
                        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN, "Only one daf allowed on a system", ""));

                    } else if ("seo".equals(emplo.getServeAs())) {
                        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN, "Only one seo allowed on a system", ""));

                    } else if (emplo.getServeAs().equals("dirdept") && emplo.getDepartment().getDeptCode().equals(d)) {
                        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN, "Only dir dept   allowed on a system", ""));
//
                    } else {
                        new EmployeeDao().create(employee);

                        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, employee.getFname() + ": saved", ""));

                        new mail.MailSender().sendMail("mrugera@gmail.com", "mrugera@gmail.com", "rugerangabo", employee.getUsername(), "ORSGS Mail Confirmation", "<h1>Below is your username and password to use on ORSGS</h1><p>Your new username is " + employee.getUsername() + " and your password is " + employee.getPassword() + "</p>");
                        empList = new EmployeeDao().allEmployee();
                    }
//                    if (emplo.getServeAs().equals("admin")) {
//                        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN, "Only one admin allowed on a system", ""));
//                    } else if (emplo.getServeAs().equals("hr")) {
//                        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN, "Only on hr allowed on a system", ""));
//                    } else if (emplo.getServeAs().equals("seo")) {
//                        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN, "Only one seo allowed on a system", ""));
//
//                    } else if (emplo.getServeAs().equals("daf")) {
//                        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN, "Only one daf allowed on a system", ""));
//
//                    }                  
//                    else {
//                        new EmployeeDao().create(employee);
//
//                        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, employee.getFname() + ": saved", ""));
//
//                        new mail.MailSender().sendMail("mrugera@gmail.com", "mrugera@gmail.com", "rugerangabo", employee.getUsername(), "ORSGS Mail Confirmation", "<h1>Below is your username and password to use on ORSGS</h1><p>Your new username is " + employee.getUsername() + " and your password is " + employee.getPassword() + "</p>");
//                        empList = new EmployeeDao().allEmployee();
//                    }
                }

            } catch (Exception e) {
//                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(e.getMessage()));
//                e.printStackTrace();
            }

        } else {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN, employee.getID() + ": exist", ""));

        }

    }

    public void saveGoods() {

        Good g = new GoodDao().getGoodCode(good.getGoodcode());
        if (g == null) {
            try {
                Employee e = new EmployeeDao().retrieveUsername(logedInusername);

                good.setTotalPrice(good.getPricePerUnit() * good.getQuantity());

                good.setStateGood(stateItems);

                new GoodDao().create(good);
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(good.getGoodName() + " saved successifly"));

            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(good.getGoodName() + " already exist.Please update it"));

        }
    }

    public List<Employee> fetchAllEmployee() {
        return new EmployeeDao().allEmployee();
    }

    public List<ReturnCart> fetchAllReturn() {
        return new ReturnCartDao().getAllReturn();
    }

    public List<ReturnTable> fetchAllReturnTable() {
        return new ReturnTableDao().getPendingReturnHR();
    }

    public List<ReturnTable> fetchApprovedReturn() {
        return new ReturnTableDao().getAllApprovedReturns();
    }

    public List<GoodList> fetchAllGoodListHR(String i) {
        return new GoodListDao().getAllGoodListInfoBasedRequeCode(i);
    }

    public List<RequisitionServiceCartList> fetchAllServiceRequisition(String sre) {
        return new RequisitionServiceCartListDao().getAllRequisitionServiceInfoBasedRequeCode(sre);
    }

    public List<GoodList> fetchGoodListbyRequisitionNum(String reca) {
        return new GoodListDao().getAllGoodListInfoBasedRequeCode(reca);
    }

    public List<RequestCartList> fetchAllRequestCartList() {
        return new RequestCartListDao().allrequestCartList();
    }

    public List<RequestCartList> fetchGoodStaff(String rcode) {
        return new RequestCartListDao().getRequestedGoodQuantityReceived(rcode);
    }

    public List<RequestCart> fetchAllRequestCart() {
        return new RequestCartDao().allrequestCart();
    }

    public List<RequestCartList> fetchRequestOnReturn(String r) {
        return new RequestCartListDao().getRequestCartListQuantity(r);
    }

    public List<RequestCartList> fetchAllRequestByRequeList(String recaId) {
        return new RequestCartListDao().getAllRequestInfoBasedRequeCode(recaId);

    }

    public List<GoodList> fetchAllGoodCartListDepa(String reCode) {
        return new GoodListDao().getAllGoodListInfoBasedRequeCode(reCode);
    }

    public List<RequisitionServiceCartList> fetchAllRequisitionServiceListDepa(String reCode) {
        return new RequisitionServiceCartListDao().getAllRequisitionServiceInfoBasedRequeCode(reCode);

    }

    public List<RequisitionCart> fetchAllRequisitionCart() {
        return new RequisitionCartDao().allApprovedGoodRequiRecord();
    }

    public List<RequisitionCart> fetchApprovedGoodRequisition() {
        return new RequisitionCartDao().getRequisitionApproved();
    }

    public List<RequisitionCart> fetchPendingGoodRequisition() {
        return new RequisitionCartDao().getPendingGoodRequisition();
    }

    public List<RequestCartList> fetchAllRequestByRequeListOnApprove(String recaId) {
        return new RequestCartListDao().getAllRequestInfoBasedRequeCodeHR(recaId);

    }

    public void goTOApproveEmployee(String rcc) {
        this.id = rcc;
        rcc = "ListofRequestHR.xhtml";
        hrpage = rcc;

    }

    public String goTOApproveEmployee1(String rcc) {
        this.id = rcc;
        hrpage = "ListofRequestHR.xhtml";
        return hrpage;
    }

    public void givemeRequestCart(RequestCart r) {
        this.requestcart = r;

    }

    public void givemeGoodRequisition(RequisitionCart rqc) {
        this.requisitioncart = rqc;
    }

    public void givemeRequisitionServiceCart(RequisitionServiceCart rsc) {
        this.requiservicecart = rsc;
    }

    public void givemeRequiServCartList(RequisitionServiceCartList rqsl) {
        this.requiservicecartlist = rqsl;
    }

    public void givemeReturnTabel(ReturnTable rta) {
        this.returntable = rta;
    }

//    public List<RequestCartList> fetchAllRequestCartList(){
//        return (List<RequestCartList>) new RequestCartListDao().getAllrequestCARTID(requestcart.getRequestCode());
//    }
//    public List<Requisition> fetchAllRequisition() {
//        return new RequisitionCartDao().allRequisitionDone();
//    }
    public List<Department> fetchAllDepartment() {
        return new DepartmentDao().allDepartment();
    }

    public List<Good> fetchAllGood() {

        return new GoodDao().allExistingGood();
    }

    public void saveDepartment() {
        Department de = deptdao.getDeptID(department.getDeptCode());
        if (de == null) {
            try {
                deptdao.create(department);
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(department.getDeptName() + " well added"));
                existingDepartment = new DepartmentDao().allDepartment();

            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(department.getDeptName() + " already exist"));

        }

    }

    public String login() {
        Employee e = ed.ConfirmLogin(employee.getUsername(), employee.getPassword());
        Employee em = ed.retrieveUsername(employee.getUsername());

//        Employee emp=ed.getEmpId(employee.getID());
//        Employee emp=ed.getEmpId(employee.getID());
        logedInusername = em.getUsername();
//        logedInID=emp.getID();

        if (e == null) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(" Wrong Information"));

        } else if ("Admin".equalsIgnoreCase(e.getServeAs())) {

            HttpSession session = (HttpSession) FacesContext.getCurrentInstance().getExternalContext().getSession(false);
            session.setAttribute("user", e);
            session.setAttribute("LogName", logedInusername);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(employee.getFname() + " " + employee.getLname()));
            return "adminForm1.xhtml";
        } else if ("hr".equalsIgnoreCase(e.getServeAs())) {
            HttpSession session = (HttpSession) FacesContext.getCurrentInstance().getExternalContext().getSession(false);
            session.setAttribute("user", e);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(employee.getFname() + " " + employee.getLname()));
            listedeRequestHR = new RequestCartDao().allrequestCart();
            listedeRequestHRApproval = new RequestCartDao().getRequestAccordingHRApprove("verified", "pending");
            listedeRequisitionGoodHR = new RequisitionCartDao().getRecordApplicant(em.getID());
            listedeCommentedRequisitionGoodHR = new RequisitionCartDao().getCommentedApplicant(em.getID());
            listedeRequisitionServiceAccordingHRApprove = new RequisitionServiceCartDao().getRequisitionServiceAccordingHRApprove();
            listedeGoodListApproved = new GoodListDao().getAllGoodListConfirmed("verified", "verified", "verified");

            return "hrForm1.xhtml";
        } else if ("Staff".equalsIgnoreCase(e.getServeAs())) {
            HttpSession session = (HttpSession) FacesContext.getCurrentInstance().getExternalContext().getSession(false);
            session.setAttribute("user", e);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(employee.getFname() + " " + employee.getLname()));
            listedeCartAccordingApplicant = new RequestCartListDao().getRequestCartListQuantity(em.getID());
            listedeRequestAccordingApplicant = new RequestCartDao().getRecordApplicant(em.getID(), "pending");
            listedeGoodExisting = new GoodDao().allExistingGood();
            listedeCommentedRequestApplicant = new RequestCartDao().getCommentedRequestApplicant(em.getID());
            listeofPendingServiceRequisitionApplicant = new RequisitionServiceCartDao().getpendingRequisitionbyApplicant(em.getID());
            listeofApprovedServiceRequisitionApplicant = new RequisitionServiceCartDao().getApprovedRequisitionbyApplicant(em.getID());

//            listedeRetour=new ReturnCartDao().getAllReturn();
            return "applicantForm1.xhtml";
        } else if ("daf".equalsIgnoreCase(e.getServeAs())) {
            HttpSession session = (HttpSession) FacesContext.getCurrentInstance().getExternalContext().getSession(false);
            session.setAttribute("user", e);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(employee.getFname() + " " + employee.getLname()));

            listedePendingDafrequisition = new RequisitionCartDao().getPendingRequisitionDaf("pending", "verified");
//            listedePendingDafServiceRequi = new RequisitionServiceCartDao().getPendingRequisitionServiceDaf("pending", "verified", "verified");
            return "dafForm.xhtml";
        } else if ("dirdept".equalsIgnoreCase(e.getServeAs())) {
            HttpSession session = (HttpSession) FacesContext.getCurrentInstance().getExternalContext().getSession(false);
            session.setAttribute("user", e);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(employee.getFname() + " " + employee.getLname()));
            listedeRequestDept = new RequestCartDao().getRequestAccordingDepartment(em.getDepartment().getDeptCode());
            listedeRequisitionGoodDept = new RequisitionCartDao().getRequisitionCartAccordDept(em.getDepartment().getDeptCode());
            listedeRequisitionServiceDept = new RequisitionServiceCartDao().getPendingDeptServiceRequi(em.getDepartment().getDeptCode());
            listedeReturnDept = new ReturnCartDao().getReturnAccordingDepartment("pending", em.getDepartment().getDeptCode());
            return "chefDeptForm1.xhtml";
        } else if ("secretarySE".equalsIgnoreCase(e.getServeAs())) {
            HttpSession session = (HttpSession) FacesContext.getCurrentInstance().getExternalContext().getSession(false);
            session.setAttribute("user", e);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(employee.getFname() + " " + employee.getLname()));

            return "secretarySEOForm.xhtml";
        } else if ("seo".equalsIgnoreCase(e.getServeAs())) {
            HttpSession session = (HttpSession) FacesContext.getCurrentInstance().getExternalContext().getSession(false);
            session.setAttribute("user", e);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(employee.getFname() + " " + employee.getLname()));

            listedePendingSEOrequisition = new RequisitionCartDao().getPendingRequisitionSEO("verified", "verified", "pending");
            listedePendingServiceSEOrequisition = new RequisitionServiceCartDao().getPendingServiceRequisitionSEO("verified", "verified", "verified", "pending");

            return "seoForm.xhtml";

        }
        return "loginForm.xhtml";
    }

    public String returnEmployeeData(Employee e) {
        this.employee = e;
        return "updateEmployeeInfo.xhtml";
    }

    public void returnEmployeeInfor(Employee emplo) {
        this.employee = emplo;

    }

//    public void saveNewRequestDB() {
//        try {
//
//            for (RequestCartList re : this.listedeCart) {
//
//                RequestCart rc = new RequestCartDao().geRequestCartCode(requestcart.getRequestCode());
//                re.setRequestcart(rc);
//                Good g = new GoodDao().getGoodCode(good.getGoodcode());
//                re.setGood(g);
//
//                new RequestCartListDao().create(re);
//
//            }
//
//        } catch (Exception e) {
//        }
//    }
    public void updateEmployee() {
        try {
            Department d = new DepartmentDao().getDeptID(department.getDeptCode());
            employee.setDepartment(d);
            new EmployeeDao().update(employee);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(employee.getLname() + " updated"));
        } catch (Exception e) {
        }
    }

    ///////////////////////////////////////////////////////
    private String requestcartCode() {
        String st = new RequestCartDao().getLastRequestCartCode();
//        String st="000/2018";
        String[] t = st.split("/");
        int i = Integer.parseInt(t[0]) + 1;

        if (i < 10) {
            return "00" + i + "/2018";
        } else if (i < 100 && i >= 10) {
            return "0" + i + "/2018";
        } else {
            return i + "/2018";
        }

    }

    private String requestcartCode1() {
//        String st = new RequestCartDao().getLastRequestCartCode();
        String st = "000/2018";
        String[] t = st.split("/");
        int i = Integer.parseInt(t[0]) + 1;

        if (i < 10) {
            return "00" + i + "/2018";
        } else if (i < 100 && i >= 10) {
            return "0" + i + "/2018";
        } else {
            return i + "/2018";
        }

    }
//    private String requisitioncartNo1(){
//        String t=new RequisitionCartDao().getLastRequestCartCode();
//        String tt[]= t.split("/");
//        int i=Integer.parseInt(tt[0])+1;
//        if(i<10){
//            return "MHC/RQST/00"+i;
//        }
//        else if(i < 100 && i >= 10){
//            return "MHC/RQST/0"+i;
//        }
//        else{
//            return "MHC/RQST/"+i;
//        }
//    }
    //////////////////////////////////////////////////////

//    private int ItemNumber() {
//        int n = new RequestCartListDao().getLastRequestCartListcartID(requestcartList.getCartID());
//        return n + 1;
//    }
    //////////////////////////////////////////////////////
    private String returnCode() {
        String st = new ReturnTableDao().getLastRecordReturnTable();
        String[] m = st.split("/");
        int i = Integer.parseInt(m[2]) + 1;

        if (i < 10) {
            return "MHC/SIR/00" + i;
        } else if (i < 100 && i >= 10) {
            return "MHC/SIR/0" + i;
        } else {
            return "MHC/SIR/" + i;
        }
    }

    private String requiserviceNumber() {
        String st = new RequisitionServiceCartDao().getLastRecordRequiServ();
        String[] m = st.split("/");
        int i = Integer.parseInt(m[2]) + 1;

        if (i < 10) {
            return "MHC/SRVREQUI/00" + i;
        } else if (i < 100 && i >= 10) {
            return "MHC/SRVREQUI/0" + i;
        } else {
            return "MHC/SRVREQUI/" + i;
        }
    }

    private String requiGoodNumber() {
        String st = new RequisitionCartDao().getRequisitionCartLastRecord();
        String[] m = st.split("/");
        int i = Integer.parseInt(m[2]) + 1;

        if (i < 10) {
            return "MHC/GDREQUI/00" + i;
        } else if (i < 100 && i >= 10) {
            return "MHC/GDREQUI/0" + i;
        } else {
            return "MHC/GDREQUI/" + i;
        }
    }

    private String requestCode() {

        String st = new RequestCartDao().getLastRequestCartCode();
        String[] t = st.split("/");
        int i = Integer.parseInt(t[0]) + 1;
        if (i < 10) {
            return "00" + i + "/2018";
        } else if (i < 100 && i >= 10) {
            return "0" + i + "/2018";
        } else {
            return i + "/2018";
        }

    }
//

//    private int requestNumber() {
//        int n = new StoreOutRequestDao().getLastRequestNumber(requestCode());
//        return n + 1;
//    }
    public void requestCartListInfo(RequestCartList rqlist) {
        this.requestcartList = rqlist;

    }

    public void confirmReturnHR(ReturnTable rt) {
        this.returntable = rt;

        try {
            Good gd = new GoodDao().getGoodCode(rt.getRequestcartlist().getGood().getGoodcode());
            RequestCartList rlist = new RequestCartListDao().getRequestCartListCode(rt.getRequestcartlist().getCartID());

            List<ReturnTable> ret = new ReturnTableDao().takeInfoConfirmreturn(rt.getReturnCode(), rt.getRequestcartlist().getCartID(), rt.getRequestcartlist().getGood().getGoodcode());

            for (ReturnTable rtable : ret) {
                Double d = rlist.getQuantityreceived() - rtable.getQuantityReturned();
                ReturnTable r = new ReturnTableDao().getReturNo(rtable.getReturnCode());
                if (r.getStateofreturn().equalsIgnoreCase("working")) {

                    Double newQuantity = rtable.getQuantityReturned() + gd.getQuantity();

                    rlist.setQuantityreceived(d);
                    gd.setQuantity(newQuantity);
                    new RequestCartListDao().update(rlist);
                    rtable.setReturndecision("approved");
                    Employee e = ed.retrieveUsername(logedInusername);
                    rtable.setLogisticApprovalName(e.getFname() + " " + e.getLname());
                    rtable.setApprovalDate(new Date());
                    new ReturnTableDao().update(rtable);
                    new GoodDao().update(gd);

                    FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(rt.getRequestcartlist().getGood().getGoodName() + " returned in our store"));
                } else {
                    rlist.setQuantityreceived(d);
                    new RequestCartListDao().update(rlist);
                    rtable.setReturndecision("approved");
                    Employee e = ed.retrieveUsername(logedInusername);
                    rtable.setLogisticApprovalName(e.getFname() + " " + e.getLname());
                    rtable.setApprovalDate(new Date());
                    new ReturnTableDao().update(rtable);
                    gd.setDamagedquantity(rtable.getQuantityReturned());
                    new GoodDao().update(gd);
//
//                    damagedgood.setDamIdentN(UUID.randomUUID().toString());
//                    damagedgood.setGood(gd);
//                    damagedgood.setQuantity(rtable.getQuantityReturned());
//
//                    new DamagedGoodDao().create(damagedgood);
                    FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(rt.getRequestcartlist().getGood().getGoodName() + "  return done"));
                }
                fetchAllReturnTable();
                fetchAllGood();
            }
        } catch (Exception e) {
        }
    }

    public void confirmRequestHR() {

        try {

            RequestCart r = new RequestCartDao().geRequestCartCode(requestcartList.getRequestcart().getRequestCode());
            Good g = new GoodDao().getGoodCode(requestcartList.getGood().getGoodcode());

            List<RequestCartList> testLogisticApprovalRequest = new RequestCartListDao().getCartIdRequestCodeGoodCode(requestcartList.getCartID(), requestcartList.getGood().getGoodcode(), requestcartList.getRequestcart().getRequestCode());
            for (RequestCartList rqclist : testLogisticApprovalRequest) {

                {

                    if (requestcartList.getSta().equals("approved")) {

                        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Item already delivered to " + requestcartList.getRequestcart().getEmployee().getFname()));

                    } else {
                        if (requestcartList.getQuantityreceived() > 1) {
                            if (requestcartList.getQuantityreceived() <= g.getQuantity()) {
                                if (requestcartList.getQuantityreceived() <= requestcartList.getQuantityrequested()) {
                                    Double gd = requestcartList.getGood().getQuantity() - requestcartList.getQuantityreceived();
                                    g.setQuantity(gd);
                                    rqclist.setStateRequestcartLi(true);
                                    requestcartList.setSta("approved");

                                    r.setLogisticApproval("approved");
                                    r.setRequestStatus("approved");
                                    Employee e = ed.retrieveUsername(logedInusername);
                                    r.setLogisticApprovalName(e.getFname() + " " + e.getLname());
                                    r.setLogisticConfirmDate(new Date());
                                    new RequestCartListDao().update(requestcartList);
                                    new RequestCartDao().update(r);
                                    new GoodDao().update(g);
                                    FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(requestcartList.getGood().getGoodName() + " well assigned  to " + requestcartList.getRequestcart().getEmployee().getFname()));
                                    allApprovedRequestHR();
                                    listedeRequestHRApproval = new RequestCartDao().getRequestAccordingHRApprove("verified", "pending");
                                } else {
                                    FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("You cant give much more quantity than requested"));
                                }

                            } else {
                                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("that too much"));
                            }

                        } else {
                            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("that too low"));
                        }
                    }
                }

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

//        try {
//
//            RequestCart r = new RequestCartDao().geRequestCartCode(requestcartList.getRequestcart().getRequestCode());
//            Good g = new GoodDao().getGoodCode(requestcartList.getGood().getGoodcode());
//
//            List<RequestCartList> testLogisticApprovalRequest = new RequestCartListDao().getCartIdRequestCodeGoodCode(requestcartList.getCartID(), requestcartList.getGood().getGoodcode(), requestcartList.getRequestcart().getRequestCode());
//            for (RequestCartList rqclist : testLogisticApprovalRequest) {
//
//                if (rqclist.isStateRequestcartLi()) {
//                    FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Item already delivered to " + requestcartList.getRequestcart().getEmployee().getFname()));
//
//                } else {
////                    if (requestcartList.getQuantityreceived() > requestcartList.getQuantityrequested()) {
////                        if (requestcartList.getQuantityreceived() >= requestcartList.getGood().getQuantity()) 
//                    {
//                        if (requestcartList.getQuantityreceived() > 1) {
//                            Double gd = requestcartList.getGood().getQuantity() - requestcartList.getQuantityreceived();
//                            g.setQuantity(gd);
//                            rqclist.setStateRequestcartLi(true);
//                            rqclist.setSta("approved");
//
//                            Employee em = new EmployeeDao().retrieveIdbyUsername("logedInusername");
//                            r.setLogisticApprovalName(em.getFname() + " " + em.getLname());
//                            r.setLogisticApproval("approved");
//                            r.setRequestStatus("approved");
//                            new RequestCartListDao().update(requestcartList);
//                            new RequestCartDao().update(r);
//                            new GoodDao().update(g);
//                            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(requestcartList.getGood().getGoodName() + " well assigned  to " + requestcartList.getRequestcart().getEmployee().getFname()));
//
//                        } else {
//                            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("that too low"));
//                        }
//                    }
////                        else {
////                            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("You cant afford this.Reduce quantity"));
////
////                        }
//
////                    }
////                else {
////                        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("The quantity you are giving is greater than the requested"));
////
////                    }
//                }
//
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
    }

    public void editedRequestApplicant() {
        try {
            RequestCart rc = new RequestCartDao().geRequestCartCode(requestcartList.getRequestcart().getRequestCode());
            rc.setAppliComment("commented");
            new RequestCartDao().update(rc);
            new RequestCartListDao().update(requestcartList);

            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(requestcartList.getGood().getGoodName() + " edited"));
            requestcartList = new RequestCartList();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void generateApprovedRequests(String requeNumber) {

        Document doc = new Document(new Rectangle(600, 800));
        try {

            try {
                final int smallborder = 0, mediumborder = 1, largeborder = 2;
                final int tablewidth = 105, largepadding = 10, smallpadding = 5;

                Font XLARGE_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 12, BaseColor.BLACK);
                Font LARGE_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 11, BaseColor.BLACK);
                Font LARGE_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 11, BaseColor.BLACK);
                Font MEDIUM_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 10, BaseColor.BLACK);
                Font MEDIUM_BOLD_UNDERLINE = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 10, com.itextpdf.text.Font.UNDERLINE, BaseColor.BLACK);
                Font MEDIUM_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 10, BaseColor.BLACK);
                Font SMALL_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 8, BaseColor.BLACK);
                Font SMALL_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 8, BaseColor.BLACK);
                PdfWriter writer = PdfWriter.getInstance(doc, new FileOutputStream("E:/test11.pdf"));
                doc.open();
                Image image = Image.getInstance("C:\\Users\\ElitBook\\Desktop\\Online Requisition System For Goods and Services\\web\\MHCImages\\mhcEn2.png");
                image.scaleAbsolute(560, 200);
                PdfPTable head = new PdfPTable(1);
                head.setWidths(new float[]{105f});
                head.setWidthPercentage(105);

                //head.writeSelectedRows(0, -1, 10, head.getTotalHeight() + 590, writer.getDirectContent());
                PdfPCell celo = new PdfPCell();
                celo.addElement(image);
                celo.setUseVariableBorders(true);
                celo.setBorderWidth(0);

                celo.setPadding(0);

                celo.setBorderWidthRight(smallborder);
                head.addCell(celo);

                doc.add(head);
                List<RequestCartList> allreque = new RequestCartListDao().getAllRequestInfoBasedRequeCode(requeNumber);
                int i = 1;
                PdfPTable bd = new PdfPTable(3);
                bd.setWidths(new float[]{30f, 65f, 30f});
                bd.setWidthPercentage(tablewidth);
                PdfPCell gr = new PdfPCell();
//              gr = new PdfPCell(new Paragraph("Promoting freedom, responsibility and professionalism of media ",SMALL_BOLD));
//gr.setPaddingTop(largepadding);
//gr.setPaddingBottom(5);
////gr.setPaddingLeft(smallpadding);
//gr.setBorderWidth(0);
//gr.setBorderWidthBottom(largeborder);
//gr.setColspan(2);
//     bd.addCell(gr);
//      gr = new PdfPCell(new Paragraph(" ",SMALL_BOLD));
//gr.setPaddingTop(largepadding);
//gr.setPaddingBottom(10);
//gr.setPaddingLeft(smallpadding);
//gr.setBorderWidth(0);
//     bd.addCell(gr);

                gr = new PdfPCell(new Paragraph(" ", SMALL_BOLD));
                gr.setPaddingTop(largepadding);
                gr.setPaddingBottom(20);
                gr.setBorderWidth(0);

                RequestCart r = new RequestCartDao().geRequestCartCode(requeNumber);
                bd.addCell(gr);
                gr = new PdfPCell(new Paragraph("STOCKOUT BILL NO: " + r.getRequestCode(), SMALL_BOLD));
                gr.setPaddingTop(largepadding);
//gr.setPaddingLeft(smallpadding);
                gr.setBorderWidth(0);
                gr.setColspan(2);

                bd.addCell(gr);

                gr = new PdfPCell(new Paragraph("DEPARTMENT: " + r.getEmployee().getDepartment().getDeptName(), SMALL_BOLD));
//gr.setPaddingTop(largepadding);
//gr.setPaddingLeft(smallpadding);
                gr.setBorderWidth(0);
                gr.setPaddingBottom(10);
                gr.setColspan(3);
//gr.setBorderWidth(mediumborder);
                bd.addCell(gr);
                gr = new PdfPCell(new Paragraph("Date:" + r.getRequestDate(), SMALL_BOLD));
                gr.setPaddingTop(largepadding);
//gr.setPaddingLeft(smallpadding);
                gr.setBorderWidthBottom(largeborder);

                gr.setPaddingBottom(20);
                gr.setColspan(3);
                gr.setBorderWidth(0);
                bd.addCell(gr);

                doc.add(bd);

                PdfPTable payer = new PdfPTable(4);
                payer.setWidths(new float[]{10f, 45f, 30f, 30f});
                payer.setWidthPercentage(tablewidth);
                PdfPCell celp = new PdfPCell();
                celp = new PdfPCell(new Paragraph("S/N", SMALL_BOLD));
                celp.setPaddingLeft(10);
//celp.setPaddingTop(largepadding);
                celp.setBorderWidthLeft(largeborder);
//celp.setBorderWidthTop(smallborder);
                celp.setBorderWidth(mediumborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Article", SMALL_NORMAL));
                celp.setBorderWidthTop(smallborder);
//celp.setPaddingTop(largepadding);
//celp.setBorderWidthRight(largeborder);
                celp.setBorderWidth(mediumborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Requested Quality ", SMALL_BOLD));
                celp.setPaddingLeft(10);
                celp.setBorderWidthTop(smallborder);
                celp.setBorderWidth(mediumborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Received Quantity", SMALL_NORMAL));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);
                for (RequestCartList rlist : allreque) {

                    //   for(int i=1;i<10;i++){
                    celp = new PdfPCell(new Paragraph(i + " ", SMALL_BOLD));
                    celp.setPaddingLeft(10);
                    celp.setBorderWidthLeft(largeborder);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);
                    celp = new PdfPCell(new Paragraph("" + rlist.getGood().getGoodName(), SMALL_NORMAL));

                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph(" " + rlist.getQuantityrequested(), SMALL_BOLD));
                    celp.setPaddingLeft(10);
//celp.setBorderWidthLeft(largeborder);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setPaddingBottom(10);
//celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);
                    celp = new PdfPCell(new Paragraph("" + rlist.getQuantityreceived(), SMALL_NORMAL));
//celp.setBorderWidthTop(smallborder);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    i++;
                }
                celp = new PdfPCell(new Paragraph(" ", SMALL_BOLD));
                celp.setPaddingLeft(10);
                celp.setPaddingTop(largepadding);
                celp.setBorderWidthLeft(largeborder);
                celp.setRowspan(2);
                celp.setBorderWidth(mediumborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph(" Requested by:" + r.getEmployee().getFname(), SMALL_NORMAL));
//celp.setBorderWidthTop(smallborder);
                celp.setPaddingTop(largepadding);
                celp.setBorderWidthBottom(0);
                celp.setPaddingBottom(30);
                celp.setBorderWidth(mediumborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Approved By: " + r.getDeptApprovalName(), SMALL_BOLD));
                celp.setPaddingLeft(10);
                celp.setBorderWidthBottom(0);
                celp.setBorderWidth(mediumborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Verified by:" + r.getLogisticApprovalName(), SMALL_NORMAL));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthBottom(0);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph(" ............................", SMALL_NORMAL));
                celp.setBorderWidthTop(smallborder);
                celp.setPaddingTop(largepadding);
                celp.setPaddingBottom(40);
                celp.setPaddingBottom(50);
                celp.setBorderWidth(mediumborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Director of Department", SMALL_BOLD));
                celp.setPaddingLeft(10);
                celp.setBorderWidthTop(smallborder);
                celp.setBorderWidth(mediumborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("In charge of STORE", SMALL_NORMAL));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthTop(smallborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Received by: ." + r.getEmployee().getFname() + " " + r.getEmployee().getLname(), SMALL_BOLD));
                celp.setPaddingTop(largepadding);
                celp.setFixedHeight(50);
//celp.setPaddingLeft(10);
                celp.setColspan(4);
                celp.setBorderWidth(smallborder);
                payer.addCell(celp);
                doc.add(payer);
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(r.getRequestCode() + " downloaded"));
                doc.close();
            } catch (Exception e) {

            }

        } catch (Exception ex) {
        }

    }

    public void allservicerequisitionrapport() throws Exception {
        FacesContext fc = FacesContext.getCurrentInstance();
        ExternalContext ec = fc.getExternalContext();
        String fileName = " allApprovedServiceRequisitionRapport.pdf";
        String contentType = "application/pdf";
        ec.responseReset();
        ec.setResponseContentType(contentType);
        ec.setResponseHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");

        OutputStream out = ec.getResponseOutputStream();

        Document doc = new Document(new Rectangle(600, 800));
        PdfWriter.getInstance(doc, out);
        LineSeparator ls = new LineSeparator();
        try {
            try {
                final int smallborder = 0, mediumborder = 1, largeborder = 2;
                final int tablewidth = 105, largepadding = 10, smallpadding = 5;

                Font XLARGE_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 12, BaseColor.BLACK);
                Font LARGE_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 11, BaseColor.BLACK);
                Font LARGE_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 11, BaseColor.BLACK);
                Font MEDIUM_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 10, BaseColor.BLACK);
                Font MEDIUM_BOLD_UNDERLINE = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 10, com.itextpdf.text.Font.UNDERLINE, BaseColor.BLACK);
                Font MEDIUM_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 10, BaseColor.BLACK);
                Font SMALL_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 8, BaseColor.BLACK);
                Font SMALL_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 8, BaseColor.BLACK);
//                PdfWriter writer = PdfWriter.getInstance(doc, new FileOutputStream("E:/newGoodRequest.pdf"));
                doc.open();

                doc.open();
                Image image = Image.getInstance("C:\\Users\\ElitBook\\Desktop\\Online Requisition System For Goods and Services\\web\\MHCImages\\mhcEn2.png");
                image.scaleAbsolute(560, 200);
                PdfPTable head = new PdfPTable(1);
                head.setWidths(new float[]{105f});
                head.setWidthPercentage(105);

                PdfPCell celo = new PdfPCell();
                celo.addElement(image);
                celo.setUseVariableBorders(true);
                celo.setBorderWidth(0);

                celo.setPadding(0);

                celo.setBorderWidthRight(smallborder);
                head.addCell(celo);

                doc.add(head);
                List<RequisitionServiceCartList> rl = new RequisitionServiceCartListDao().allRequisitionServiceList();

                int i = 1;
                PdfPTable bd = new PdfPTable(2);
                bd.setWidths(new float[]{140f, 5f});
                bd.setWidthPercentage(tablewidth);
                PdfPCell gr = new PdfPCell();

                gr = new PdfPCell(new Paragraph("LIST OF ALL SERVICE REQUISITION MADE  ", new Font(Font.FontFamily.HELVETICA, 8)));
                gr.setPaddingTop(largepadding);
//gr.setPaddingLeft(smallpadding);
                gr.setBorderWidth(0);
                gr.setColspan(2);

                bd.addCell(gr);

                gr = new PdfPCell(new Paragraph("", SMALL_BOLD));
                gr.setPaddingTop(largepadding);
//gr.setPaddingLeft(smallpadding);
                gr.setBorderWidth(0);
                gr.setColspan(2);

                bd.addCell(gr);

                doc.add(bd);

                PdfPTable payer = new PdfPTable(10);
                payer.setWidths(new float[]{4f, 18f, 8f, 8f, 8f, 13f, 13f, 14f, 10f, 9f});
                payer.setWidthPercentage(tablewidth);
                PdfPCell celp = new PdfPCell();
                celp = new PdfPCell(new Paragraph("S/N", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setPaddingLeft(10);
                celp.setBorderWidthLeft(largeborder);
                celp.setBorderWidth(mediumborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Service", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Quantity", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Unit/Price ", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setPaddingLeft(10);
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Total Price", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Supplier Name", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Requi Serv Number", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Requi Date", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Purchase status", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Requisition status", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                for (RequisitionServiceCartList rlist : rl) {

                    celp = new PdfPCell(new Paragraph(i + " ", SMALL_BOLD));
                    celp.setPaddingLeft(10);
                    celp.setBorderWidthLeft(largeborder);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getServicereName(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph(" " + rlist.getQuantity(), SMALL_BOLD));
                    celp.setPaddingLeft(10);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getUnitPrice(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getTotalPrice(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getSupplierName(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getRequiservicecart().getRequiServNum(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getRequiservicecart().getRequisitionDate(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getPurchaseStatus(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getRequiservicecart().getRequisitionLastDecision(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);
                    i++;

                }
                Employee eem = ed.retrieveUsername(logedInusername);
                celp = new PdfPCell(new Paragraph("Printed by: " + eem.getFname() + " " + eem.getLname(), new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setPaddingTop(largepadding);
                celp.setFixedHeight(50);
//celp.setPaddingLeft(10);
                celp.setColspan(3);
                celp.setBorderWidth(smallborder);
                payer.addCell(celp);
                Date d = new Date();
                String df = new SimpleDateFormat("yyyy-MM-dd").format(d);
                celp = new PdfPCell(new Paragraph("Printed on: ." + d, new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setPaddingTop(largepadding);
                celp.setFixedHeight(50);
//celp.setPaddingLeft(10);
                celp.setColspan(3);
                celp.setBorderWidth(smallborder);
                payer.addCell(celp);
                doc.add(payer);

                PdfPTable bd1 = new PdfPTable(1);
                bd.setWidths(new float[]{140f, 50f});
                bd.setWidthPercentage(tablewidth);
                PdfPCell gr1 = new PdfPCell();
                Date dff = new Date();
                String dfs = new SimpleDateFormat("yyyy-MM-dd").format(dff);
                Employee ee = ed.retrieveUsername(logedInusername);
                gr1 = new PdfPCell(new Paragraph("Printed by :" + ee.getFname() + " " + ee.getLname() + "                                                             on: " + dfs, new Font(Font.FontFamily.HELVETICA, 8)));
                gr1.setPaddingTop(largepadding);
                gr1.setPaddingBottom(20);
                gr1.setBorderWidth(0);

                bd1.addCell(gr1);

                doc.add(bd1);

                doc.close();
            } catch (Exception e) {
            }
        } catch (Exception e) {
        }

    }

    public void approveServiceRequiRapport() throws Exception {
        FacesContext fc = FacesContext.getCurrentInstance();
        ExternalContext ec = fc.getExternalContext();
        String fileName = " rapportApprovedServiceRequisition.pdf";
        String contentType = "application/pdf";
        ec.responseReset();
        ec.setResponseContentType(contentType);
        ec.setResponseHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");

        OutputStream out = ec.getResponseOutputStream();

        Document doc = new Document(new Rectangle(600, 800));
        PdfWriter.getInstance(doc, out);
        LineSeparator ls = new LineSeparator();
        try {
            try {
                final int smallborder = 0, mediumborder = 1, largeborder = 2;
                final int tablewidth = 105, largepadding = 10, smallpadding = 5;

                Font XLARGE_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 12, BaseColor.BLACK);
                Font LARGE_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 11, BaseColor.BLACK);
                Font LARGE_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 11, BaseColor.BLACK);
                Font MEDIUM_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 10, BaseColor.BLACK);
                Font MEDIUM_BOLD_UNDERLINE = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 10, com.itextpdf.text.Font.UNDERLINE, BaseColor.BLACK);
                Font MEDIUM_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 10, BaseColor.BLACK);
                Font SMALL_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 8, BaseColor.BLACK);
                Font SMALL_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 8, BaseColor.BLACK);
//                PdfWriter writer = PdfWriter.getInstance(doc, new FileOutputStream("E:/newGoodRequest.pdf"));
                doc.open();

                doc.open();
                Image image = Image.getInstance("C:\\Users\\ElitBook\\Desktop\\Online Requisition System For Goods and Services\\web\\MHCImages\\mhcEn2.png");
                image.scaleAbsolute(560, 200);
                PdfPTable head = new PdfPTable(1);
                head.setWidths(new float[]{105f});
                head.setWidthPercentage(105);

                PdfPCell celo = new PdfPCell();
                celo.addElement(image);
                celo.setUseVariableBorders(true);
                celo.setBorderWidth(0);

                celo.setPadding(0);

                celo.setBorderWidthRight(smallborder);
                head.addCell(celo);

                doc.add(head);
                List<RequisitionServiceCartList> rl = new RequisitionServiceCartListDao().getAllRequisitionServiceByApplicant(emId);

                int i = 1;
                PdfPTable bd = new PdfPTable(3);
                bd.setWidths(new float[]{50f, 65f, 30f});
                bd.setWidthPercentage(tablewidth);
                PdfPCell gr = new PdfPCell();

                gr = new PdfPCell(new Paragraph(" ", SMALL_BOLD));
                gr.setPaddingTop(largepadding);
                gr.setPaddingBottom(20);
                gr.setBorderWidth(0);

                Employee e = new EmployeeDao().retrieveUsername(logedInusername);
                Employee ee = new EmployeeDao().getEmpId(emId);
                bd.addCell(gr);
                gr = new PdfPCell(new Paragraph("SERVICE REQUISITION MADE BY " + ee.getFname() + " " + ee.getLname(), new Font(Font.FontFamily.HELVETICA, 10)));
                gr.setPaddingTop(largepadding);
//gr.setPaddingLeft(smallpadding);
                gr.setBorderWidth(0);
                gr.setColspan(2);

                bd.addCell(gr);

                gr = new PdfPCell(new Paragraph("DEPARTMENT: " + ee.getDepartment().getDeptName(), new Font(Font.FontFamily.HELVETICA, 10)));

                gr.setBorderWidth(0);
                gr.setPaddingBottom(10);
                gr.setColspan(3);
                bd.addCell(gr);

                doc.add(bd);

                PdfPTable payer = new PdfPTable(6);
                payer.setWidths(new float[]{5f, 20f, 20f, 20f, 20f, 20f});
                payer.setWidthPercentage(tablewidth);
                PdfPCell celp = new PdfPCell();
                celp = new PdfPCell(new Paragraph("S/N", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setPaddingLeft(10);
                celp.setBorderWidthLeft(largeborder);
                celp.setBorderWidth(mediumborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Service", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Quantity", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Unit/Price ", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setPaddingLeft(10);
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Total Price", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Supplier Name", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                for (RequisitionServiceCartList rlist : rl) {

                    celp = new PdfPCell(new Paragraph(i + " ", SMALL_BOLD));
                    celp.setPaddingLeft(10);
                    celp.setBorderWidthLeft(largeborder);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getServicereName(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph(" " + rlist.getQuantity(), SMALL_BOLD));
                    celp.setPaddingLeft(10);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getUnitPrice(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getTotalPrice(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getSupplierName(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    i++;
                }
                Employee eem = ed.retrieveUsername(logedInusername);
                celp = new PdfPCell(new Paragraph("Printed by: ." + eem.getFname() + " " + eem.getLname(), new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setPaddingTop(largepadding);
                celp.setFixedHeight(50);
//celp.setPaddingLeft(10);
                celp.setColspan(3);
                celp.setBorderWidth(smallborder);
                payer.addCell(celp);

                Date dop = new Date();
                String dopf = new SimpleDateFormat("yyyy-MM-dd").format(dop);
                celp = new PdfPCell(new Paragraph("Printed on: ." + dopf, new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setPaddingTop(largepadding);
                celp.setFixedHeight(50);
//celp.setPaddingLeft(10);
                celp.setColspan(3);
                celp.setBorderWidth(smallborder);
                payer.addCell(celp);

                doc.add(payer);

//                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage( + " downloaded"));
                doc.close();
            } catch (Exception e) {
            }
        } catch (Exception e) {
        }

    }

    public void approvedGoodRequiRapport() throws Exception {
        FacesContext fc = FacesContext.getCurrentInstance();
        ExternalContext ec = fc.getExternalContext();
        String fileName = " rapportApprovedGoodRequisition.pdf";
        String contentType = "application/pdf";
        ec.responseReset();
        ec.setResponseContentType(contentType);
        ec.setResponseHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");

        OutputStream out = ec.getResponseOutputStream();

        Document doc = new Document(new Rectangle(600, 800));
        PdfWriter.getInstance(doc, out);
        LineSeparator ls = new LineSeparator();
        try {
            try {
                final int smallborder = 0, mediumborder = 1, largeborder = 2;
                final int tablewidth = 105, largepadding = 10, smallpadding = 5;

                Font XLARGE_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 12, BaseColor.BLACK);
                Font LARGE_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 11, BaseColor.BLACK);
                Font LARGE_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 11, BaseColor.BLACK);
                Font MEDIUM_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 10, BaseColor.BLACK);
                Font MEDIUM_BOLD_UNDERLINE = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 10, com.itextpdf.text.Font.UNDERLINE, BaseColor.BLACK);
                Font MEDIUM_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 10, BaseColor.BLACK);
                Font SMALL_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 8, BaseColor.BLACK);
                Font SMALL_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 8, BaseColor.BLACK);
//                PdfWriter writer = PdfWriter.getInstance(doc, new FileOutputStream("E:/newGoodRequest.pdf"));
                doc.open();

                doc.open();
                Image image = Image.getInstance("C:\\Users\\ElitBook\\Desktop\\Online Requisition System For Goods and Services\\web\\MHCImages\\mhcEn2.png");
                image.scaleAbsolute(560, 200);
                PdfPTable head = new PdfPTable(1);
                head.setWidths(new float[]{105f});
                head.setWidthPercentage(105);

                PdfPCell celo = new PdfPCell();
                celo.addElement(image);
                celo.setUseVariableBorders(true);
                celo.setBorderWidth(0);

                celo.setPadding(0);

                celo.setBorderWidthRight(smallborder);
                head.addCell(celo);

                doc.add(head);
                List<GoodList> rl = new GoodListDao().getapprovedGoodListbyGoodcode(gdCo);

                int i = 1;
                PdfPTable bd = new PdfPTable(2);
                bd.setWidths(new float[]{140f, 60f});
                bd.setWidthPercentage(tablewidth);
                PdfPCell gr = new PdfPCell();

                Good gdd = new GoodDao().getGoodCode(gdCo);
                gr = new PdfPCell(new Paragraph("RECORDS OF GOODS REQUISITION OF A SINGLE GOOD:                                                                               " + gdd.getGoodName(), new Font(Font.FontFamily.HELVETICA, 8)));
                gr.setPaddingTop(largepadding);
//gr.setPaddingLeft(smallpadding);
                gr.setBorderWidth(0);
                gr.setColspan(2);

                bd.addCell(gr);

                gr = new PdfPCell(new Paragraph("--------------------------------------------------------------------------------------------------------------------", new Font(Font.FontFamily.HELVETICA, 8)));
                gr.setPaddingTop(20);
//                gr.setPaddingBottom(20);
                gr.setBorderWidth(0);

                bd.addCell(gr);

//                gr = new PdfPCell(new Paragraph(" ", SMALL_BOLD));
//                gr.setPaddingTop(largepadding);
//                gr.setPaddingBottom(20);
//                gr.setBorderWidth(0);
//
//                bd.addCell(gr);
                doc.add(bd);

                PdfPTable payer = new PdfPTable(7);
                payer.setWidths(new float[]{5f, 10f, 10f, 15f, 15f, 25f, 25f});
                payer.setWidthPercentage(tablewidth);
                PdfPCell celp = new PdfPCell();
                celp = new PdfPCell(new Paragraph("S/N", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setPaddingLeft(10);
                celp.setBorderWidthLeft(largeborder);
                celp.setBorderWidth(mediumborder);
                payer.addCell(celp);
//                celp = new PdfPCell(new Paragraph("Good", SMALL_NORMAL));
//                celp.setBorderWidth(mediumborder);
//                celp.setBorderWidthRight(largeborder);
//                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Quantity", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Unit/Price ", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setPaddingLeft(10);
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Total Price", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Supplier Name", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Purchase status", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Date", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                for (GoodList rlist : rl) {

                    celp = new PdfPCell(new Paragraph(i + " ", SMALL_BOLD));
                    celp.setPaddingLeft(10);
                    celp.setBorderWidthLeft(largeborder);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);

//                    celp = new PdfPCell(new Paragraph("" + rlist.getGood().getGoodcode(), SMALL_NORMAL));
//                    celp.setBorderWidth(mediumborder);
//                    celp.setBorderWidthBottom(mediumborder);
//                    payer.addCell(celp);
                    celp = new PdfPCell(new Paragraph(" " + rlist.getQuantity(), SMALL_BOLD));
                    celp.setPaddingLeft(10);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getUnitPrice(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getTotalPrice(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getSupplierName(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getPurchaseStatus(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getRequisitioncart().getRequisitionDate(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    i++;
                }

                Employee eem = ed.retrieveUsername(logedInusername);
                celp = new PdfPCell(new Paragraph("Printed by: " + eem.getFname() + " " + eem.getLname(), new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setPaddingTop(largepadding);
                celp.setFixedHeight(50);
//celp.setPaddingLeft(10);
                celp.setColspan(3);
                celp.setBorderWidth(smallborder);
                payer.addCell(celp);
                Date d = new Date();
                String df = new SimpleDateFormat("yyyy-MM-dd").format(d);
                celp = new PdfPCell(new Paragraph("Printed on: ." + d, new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setPaddingTop(largepadding);
                celp.setFixedHeight(50);
//celp.setPaddingLeft(10);
                celp.setColspan(3);
                celp.setBorderWidth(smallborder);
                payer.addCell(celp);
                doc.add(payer);

                PdfPTable bd1 = new PdfPTable(1);
                bd.setWidths(new float[]{140f, 50f});
                bd.setWidthPercentage(tablewidth);
                PdfPCell gr1 = new PdfPCell();
                Date dff = new Date();
                String dfs = new SimpleDateFormat("yyyy-MM-dd").format(dff);
                Employee ee = ed.retrieveUsername(logedInusername);
                gr1 = new PdfPCell(new Paragraph("Printed by :" + ee.getFname() + " " + ee.getLname() + "                                                             on: " + dfs, new Font(Font.FontFamily.HELVETICA, 8)));
                gr1.setPaddingTop(largepadding);
                gr1.setPaddingBottom(20);
                gr1.setBorderWidth(0);

                bd1.addCell(gr1);

                doc.add(bd1);

                doc.close();
            } catch (Exception e) {
            }
        } catch (Exception e) {
        }

    }

    public void approvedGoodRequiRapportbyApplicant() throws Exception {
        FacesContext fc = FacesContext.getCurrentInstance();
        ExternalContext ec = fc.getExternalContext();
        String fileName = " rapportApprovedGoodRequisitionbyApplicant.pdf";
        String contentType = "application/pdf";
        ec.responseReset();
        ec.setResponseContentType(contentType);
        ec.setResponseHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");

        OutputStream out = ec.getResponseOutputStream();

        Document doc = new Document(new Rectangle(600, 800));
        PdfWriter.getInstance(doc, out);
        LineSeparator ls = new LineSeparator();
        try {
            try {
                final int smallborder = 0, mediumborder = 1, largeborder = 2;
                final int tablewidth = 105, largepadding = 10, smallpadding = 5;

                Font XLARGE_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 12, BaseColor.BLACK);
                Font LARGE_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 11, BaseColor.BLACK);
                Font LARGE_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 11, BaseColor.BLACK);
                Font MEDIUM_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 10, BaseColor.BLACK);
                Font MEDIUM_BOLD_UNDERLINE = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 10, com.itextpdf.text.Font.UNDERLINE, BaseColor.BLACK);
                Font MEDIUM_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 10, BaseColor.BLACK);
                Font SMALL_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 8, BaseColor.BLACK);
                Font SMALL_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 8, BaseColor.BLACK);
//                PdfWriter writer = PdfWriter.getInstance(doc, new FileOutputStream("E:/newGoodRequest.pdf"));
                doc.open();

                doc.open();
                Image image = Image.getInstance("C:\\Users\\ElitBook\\Desktop\\Online Requisition System For Goods and Services\\web\\MHCImages\\mhcEn2.png");
                image.scaleAbsolute(560, 200);
                PdfPTable head = new PdfPTable(1);
                head.setWidths(new float[]{105f});
                head.setWidthPercentage(105);

                PdfPCell celo = new PdfPCell();
                celo.addElement(image);
                celo.setUseVariableBorders(true);
                celo.setBorderWidth(0);

                celo.setPadding(0);

                celo.setBorderWidthRight(smallborder);
                head.addCell(celo);

                doc.add(head);
                List<GoodList> rl = new GoodListDao().getapprovedGoodListbyApplicant(emId);

                int i = 1;
                PdfPTable bd = new PdfPTable(2);
                bd.setWidths(new float[]{140f, 5f});
                bd.setWidthPercentage(tablewidth);
                PdfPCell gr = new PdfPCell();

                Employee e = new EmployeeDao().getEmpId(emId);
                gr = new PdfPCell(new Paragraph("RECORDS OF GOOD REQUISITION BY APPLICANT:                                                                          " + e.getFname() + " " + e.getLname(), new Font(Font.FontFamily.HELVETICA, 10)));

                gr.setPaddingTop(largepadding);
//gr.setPaddingLeft(smallpadding);
                gr.setBorderWidth(0);
                gr.setColspan(2);

                bd.addCell(gr);
                gr = new PdfPCell(new Paragraph(" ", SMALL_BOLD));
                gr.setPaddingTop(largepadding);
                gr.setPaddingBottom(20);
                gr.setBorderWidth(0);

                bd.addCell(gr);

                doc.add(bd);

                PdfPTable payer = new PdfPTable(9);
                payer.setWidths(new float[]{5f, 15f, 10f, 10f, 10f, 15f, 10f, 15f, 15f});
                payer.setWidthPercentage(tablewidth);
                PdfPCell celp = new PdfPCell();
                celp = new PdfPCell(new Paragraph("S/N", new Font(Font.FontFamily.HELVETICA, 10)));
                celp.setPaddingLeft(10);
                celp.setBorderWidthLeft(largeborder);
                celp.setBorderWidth(mediumborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Good", new Font(Font.FontFamily.HELVETICA, 10)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Quantity", new Font(Font.FontFamily.HELVETICA, 10)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("UnitPrice ", new Font(Font.FontFamily.HELVETICA, 10)));
                celp.setPaddingLeft(10);
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Total Price", new Font(Font.FontFamily.HELVETICA, 10)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Supplier Name", new Font(Font.FontFamily.HELVETICA, 10)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Purchase Status", new Font(Font.FontFamily.HELVETICA, 10)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Requisition Date", new Font(Font.FontFamily.HELVETICA, 10)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Requisition Status", new Font(Font.FontFamily.HELVETICA, 10)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                for (GoodList rlist : rl) {

                    celp = new PdfPCell(new Paragraph(i + " ", SMALL_BOLD));
                    celp.setPaddingLeft(10);
                    celp.setBorderWidthLeft(largeborder);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getGood().getGoodcode(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph(" " + rlist.getQuantity(), SMALL_BOLD));
                    celp.setPaddingLeft(10);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getUnitPrice(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getTotalPrice(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getSupplierName(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getPurchaseStatus(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getRequisitioncart().getRequisitionDate(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getRequisitioncart().getRequisitionLastDecision(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    i++;
                }
//                Employee eem = ed.retrieveUsername(logedInusername);
//                celp = new PdfPCell(new Paragraph("Printed by: ." + eem.getFname() + " " + eem.getLname(), SMALL_BOLD));
//                celp.setPaddingTop(largepadding);
//                celp.setFixedHeight(50);
////celp.setPaddingLeft(10);
//                celp.setColspan(3);
//                celp.setBorderWidth(smallborder);
//                payer.addCell(celp);
//
//                doc.add(payer);

                Employee eem = ed.retrieveUsername(logedInusername);
                celp = new PdfPCell(new Paragraph("Printed by: " + eem.getFname() + " " + eem.getLname(), new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setPaddingTop(largepadding);
                celp.setFixedHeight(50);
//celp.setPaddingLeft(10);
                celp.setColspan(3);
                celp.setBorderWidth(smallborder);
                payer.addCell(celp);
                Date d = new Date();
                String df = new SimpleDateFormat("yyyy-MM-dd").format(d);
                celp = new PdfPCell(new Paragraph("Printed on: ." + d, new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setPaddingTop(largepadding);
                celp.setFixedHeight(50);
//celp.setPaddingLeft(10);
                celp.setColspan(3);
                celp.setBorderWidth(smallborder);
                payer.addCell(celp);
                doc.add(payer);

                PdfPTable bd1 = new PdfPTable(1);
                bd.setWidths(new float[]{140f, 50f});
                bd.setWidthPercentage(tablewidth);
                PdfPCell gr1 = new PdfPCell();
                Date dff = new Date();
                String dfs = new SimpleDateFormat("yyyy-MM-dd").format(dff);
                Employee ee = ed.retrieveUsername(logedInusername);
                gr1 = new PdfPCell(new Paragraph("Printed by :" + ee.getFname() + " " + ee.getLname() + "                                                             on: " + dfs, new Font(Font.FontFamily.HELVETICA, 8)));
                gr1.setPaddingTop(largepadding);
                gr1.setPaddingBottom(20);
                gr1.setBorderWidth(0);

                bd1.addCell(gr1);

                doc.add(bd1);

//                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage( + " downloaded"));
                doc.close();
            } catch (Exception e) {
            }
        } catch (Exception e) {
        }

    }

    public void generateRapportbyArticle() throws Exception {

        FacesContext fc = FacesContext.getCurrentInstance();
        ExternalContext ec = fc.getExternalContext();
        String fileName = " goodRequestRapport.pdf";
        String contentType = "application/pdf";
        ec.responseReset();
        ec.setResponseContentType(contentType);
        ec.setResponseHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");

        OutputStream out = ec.getResponseOutputStream();

        Document doc = new Document(new Rectangle(600, 800));
        PdfWriter.getInstance(doc, out);
        LineSeparator ls = new LineSeparator();
        try {
            try {
                final int smallborder = 0, mediumborder = 1, largeborder = 2;
                final int tablewidth = 105, largepadding = 10, smallpadding = 5;

                Font XLARGE_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 12, BaseColor.BLACK);
                Font LARGE_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 11, BaseColor.BLACK);
                Font LARGE_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 11, BaseColor.BLACK);
                Font MEDIUM_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 10, BaseColor.BLACK);
                Font MEDIUM_BOLD_UNDERLINE = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 10, com.itextpdf.text.Font.UNDERLINE, BaseColor.BLACK);
                Font MEDIUM_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 10, BaseColor.BLACK);
                Font SMALL_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 8, BaseColor.BLACK);
                Font SMALL_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 8, BaseColor.BLACK);
//                PdfWriter writer = PdfWriter.getInstance(doc, new FileOutputStream("E:/newGoodRequest.pdf"));
                doc.open();

                doc.open();
                Image image = Image.getInstance("C:\\Users\\ElitBook\\Desktop\\Online Requisition System For Goods and Services\\web\\MHCImages\\mhcEn2.png");
                image.scaleAbsolute(560, 200);
                PdfPTable head = new PdfPTable(1);
                head.setWidths(new float[]{105f});
                head.setWidthPercentage(105);

                PdfPCell celo = new PdfPCell();
                celo.addElement(image);
                celo.setUseVariableBorders(true);
                celo.setBorderWidth(0);

                celo.setPadding(0);

                celo.setBorderWidthRight(smallborder);
                head.addCell(celo);

                doc.add(head);
                List<RequestCartList> rl = new RequestCartListDao().getApprovedRequestbyGoodcode(gdCo);

                int i = 1;
                PdfPTable bd = new PdfPTable(5);
                bd.setWidths(new float[]{210f, 80f, 80f, 50f, 60});
                bd.setWidthPercentage(tablewidth);
                PdfPCell gr = new PdfPCell();

                gr = new PdfPCell(new Paragraph("RAPPORT ACCORDING TO A SINGLE ARTICLE", new Font(Font.FontFamily.HELVETICA, 10)));
                gr.setPaddingTop(largepadding);
                gr.setPaddingBottom(20);
                gr.setBorderWidth(0);

                Employee e = new EmployeeDao().retrieveUsername(logedInusername);
                Good gdD = new GoodDao().getGoodCode(gdCo);
                bd.addCell(gr);

                gr = new PdfPCell(new Paragraph("------------------------------------------------------------------------------------------------------", SMALL_BOLD));
//                gr.setPaddingTop(largepadding);
//gr.setPaddingLeft(smallpadding);
                gr.setBorderWidth(0);
                gr.setPaddingTop(30);
                gr.setPaddingLeft(-240);
//                gr.setLeft(30);
//                gr.setColspan(2);

                bd.addCell(gr);

                gr = new PdfPCell(new Paragraph(" " + gdD.getGoodName(), new Font(Font.FontFamily.HELVETICA, 8)));
                gr.setPaddingTop(largepadding);
//gr.setPaddingLeft(smallpadding);
                gr.setBorderWidth(0);
                gr.setPaddingTop(40);
                gr.setPaddingLeft(-240);
//                gr.setColspan(2);

                bd.addCell(gr);
                gr = new PdfPCell(new Paragraph("------------------------------------------------------------------------------------------------------", new Font(Font.FontFamily.HELVETICA, 8)));
//                gr.setPaddingTop(largepadding);
//gr.setPaddingLeft(smallpadding);
                gr.setBorderWidth(0);
                gr.setPaddingTop(50);
                gr.setPaddingLeft(-425);
//                gr.setColspan(2);

                bd.addCell(gr);

                gr = new PdfPCell(new Paragraph("DEPARTMENT: " + e.getDepartment().getDeptName(), new Font(Font.FontFamily.HELVETICA, 8)));

                gr.setBorderWidth(0);
                gr.setPaddingBottom(10);
                gr.setPaddingLeft(-483);
                gr.setPaddingTop(60);
//                gr.setColspan(3);
                bd.addCell(gr);

                doc.add(bd);

                PdfPTable payer = new PdfPTable(5);
                payer.setWidths(new float[]{5f, 25f, 25f, 25f, 25f});
                payer.setWidthPercentage(tablewidth);
                PdfPCell celp = new PdfPCell();
                celp = new PdfPCell(new Paragraph("S/N", new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setPaddingLeft(10);
                celp.setBorderWidthLeft(largeborder);
                celp.setBorderWidth(mediumborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Article", new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Quantity Received ", new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setPaddingLeft(10);
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Applicant", new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("RequestBillNo", new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                for (RequestCartList rlist : rl) {

                    celp = new PdfPCell(new Paragraph(i + " ", SMALL_BOLD));
                    celp.setPaddingLeft(10);
                    celp.setBorderWidthLeft(largeborder);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getGood().getGoodName(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph(" " + rlist.getQuantityreceived(), SMALL_BOLD));
                    celp.setPaddingLeft(10);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getRequestcart().getEmployee().getFname(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getRequestcart().getRequestCode(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    i++;
                }
                Employee eem = ed.retrieveUsername(logedInusername);
                celp = new PdfPCell(new Paragraph("Printed by: ." + eem.getFname() + " " + eem.getLname(), new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setPaddingTop(largepadding);
                celp.setFixedHeight(50);
//celp.setPaddingLeft(10);
                celp.setColspan(3);
                celp.setBorderWidth(smallborder);
                payer.addCell(celp);
//                   Employee eem = ed.retrieveUsername(logedInusername);
                Date printdate = new Date();
                String pda = new SimpleDateFormat("yyyy-MM-dd").format(printdate);
                celp = new PdfPCell(new Paragraph("MHC 2018..Printed on: " + pda, new Font(Font.FontFamily.COURIER, 7)));
                celp.setPaddingTop(largepadding);
                celp.setFixedHeight(50);
//celp.setPaddingLeft(10);
                celp.setColspan(3);
                celp.setBorderWidth(smallborder);
                payer.addCell(celp);

                doc.add(payer);
//                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage( + " downloaded"));
                doc.close();
            } catch (Exception e) {
            }
        } catch (Exception e) {
        }
    }

    public void generateReturnRapportbyArticle() throws Exception {

        FacesContext fc = FacesContext.getCurrentInstance();
        ExternalContext ec = fc.getExternalContext();
        String fileName = " goodReturnedRapport.pdf";
        String contentType = "application/pdf";
        ec.responseReset();
        ec.setResponseContentType(contentType);
        ec.setResponseHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");

        OutputStream out = ec.getResponseOutputStream();

        Document doc = new Document(new Rectangle(600, 800));
        PdfWriter.getInstance(doc, out);
        LineSeparator ls = new LineSeparator();
        try {
            try {
                final int smallborder = 0, mediumborder = 1, largeborder = 2;
                final int tablewidth = 105, largepadding = 10, smallpadding = 5;

                Font XLARGE_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 12, BaseColor.BLACK);
                Font LARGE_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 11, BaseColor.BLACK);
                Font LARGE_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 11, BaseColor.BLACK);
                Font MEDIUM_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 10, BaseColor.BLACK);
                Font MEDIUM_BOLD_UNDERLINE = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 10, com.itextpdf.text.Font.UNDERLINE, BaseColor.BLACK);
                Font MEDIUM_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 10, BaseColor.BLACK);
                Font SMALL_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 8, BaseColor.BLACK);
                Font SMALL_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 8, BaseColor.BLACK);
//                PdfWriter writer = PdfWriter.getInstance(doc, new FileOutputStream("E:/newGoodRequest.pdf"));
                doc.open();

                doc.open();
                Image image = Image.getInstance("C:\\Users\\ElitBook\\Desktop\\Online Requisition System For Goods and Services\\web\\MHCImages\\mhcEn2.png");
                image.scaleAbsolute(560, 200);
                PdfPTable head = new PdfPTable(1);
                head.setWidths(new float[]{105f});
                head.setWidthPercentage(105);

                PdfPCell celo = new PdfPCell();
                celo.addElement(image);
                celo.setUseVariableBorders(true);
                celo.setBorderWidth(0);

                celo.setPadding(0);

                celo.setBorderWidthRight(smallborder);
                head.addCell(celo);

                doc.add(head);
                List<ReturnTable> rl = new ReturnTableDao().getallGood(gdCo);

                int i = 1;
                PdfPTable bd = new PdfPTable(2);
                bd.setWidths(new float[]{140f, 50f});
                bd.setWidthPercentage(tablewidth);
                PdfPCell gr = new PdfPCell();

                gr = new PdfPCell(new Paragraph("RAPPORT OF RETURN FOR A SINGLE ARTICLE: ", new Font(Font.FontFamily.HELVETICA, 8)));
                gr.setPaddingTop(largepadding);
                gr.setPaddingBottom(20);
                gr.setBorderWidth(0);

                bd.addCell(gr);
                Good gd = new GoodDao().getGoodCode(gdCo);
                gr = new PdfPCell(new Paragraph("" + gdCo, SMALL_BOLD));

                gr.setBorderWidth(0);

                gr.setPaddingTop(10);

                bd.addCell(gr);

                doc.add(bd);

                PdfPTable payer = new PdfPTable(7);
                payer.setWidths(new float[]{5f, 15f, 15f, 10f, 10f, 30f, 20f});
                payer.setWidthPercentage(tablewidth);
                PdfPCell celp = new PdfPCell();
                celp = new PdfPCell(new Paragraph("S/N", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setPaddingLeft(10);
                celp.setBorderWidthLeft(largeborder);
                celp.setBorderWidth(mediumborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Article", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Quantity ", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setPaddingLeft(10);
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("State", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("ReturnNum", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Returned by", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Date", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                for (ReturnTable rlist : rl) {

                    celp = new PdfPCell(new Paragraph(i + " ", SMALL_BOLD));
                    celp.setPaddingLeft(10);
                    celp.setBorderWidthLeft(largeborder);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getRequestcartlist().getGood().getGoodName(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph(" " + rlist.getQuantityReturned(), SMALL_BOLD));
                    celp.setPaddingLeft(10);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getStateofreturn(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getReturnCode(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getRequestcartlist().getRequestcart().getEmployee().getFname(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);
                    celp = new PdfPCell(new Paragraph("" + rlist.getApprovalDate(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    i++;
                }
                Employee eem = ed.retrieveUsername(logedInusername);
                celp = new PdfPCell(new Paragraph("Printed by: ." + eem.getFname() + " " + eem.getLname(), new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setPaddingTop(largepadding);
                celp.setFixedHeight(50);
//celp.setPaddingLeft(10);
                celp.setColspan(3);
                celp.setBorderWidth(smallborder);
                payer.addCell(celp);
//              
                Date dp = new Date();
                String dsf = new SimpleDateFormat("yyyy-MM-dd").format(dp);
                celp = new PdfPCell(new Paragraph("Printed on: ." + dsf, new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setPaddingTop(largepadding);
                celp.setFixedHeight(50);
//celp.setPaddingLeft(10);
                celp.setColspan(3);
                celp.setBorderWidth(smallborder);
                payer.addCell(celp);

                doc.add(payer);

                PdfPTable bd1 = new PdfPTable(1);
                bd.setWidths(new float[]{140f, 50f});
                bd.setWidthPercentage(tablewidth);
                PdfPCell gr1 = new PdfPCell();
                Date df = new Date();
                String dfs = new SimpleDateFormat("yyyy-MM-dd").format(df);
                Employee ee = ed.retrieveUsername(logedInusername);
                gr1 = new PdfPCell(new Paragraph("Printed by :" + ee.getFname() + " " + ee.getLname() + "                                                             on: " + dfs, new Font(Font.FontFamily.HELVETICA, 8)));
                gr1.setPaddingTop(largepadding);
                gr1.setPaddingBottom(20);
                gr1.setBorderWidth(0);

                bd1.addCell(gr1);

                doc.add(bd1);

                doc.close();
            } catch (Exception e) {
            }
        } catch (Exception e) {
        }
    }

    public void generateGoodRequiRapportbyTime() throws Exception {
        FacesContext fc = FacesContext.getCurrentInstance();
        ExternalContext ec = fc.getExternalContext();
        String fileName = " goodRequiRapportbyTime.pdf";
        String contentType = "application/pdf";
        ec.responseReset();
        ec.setResponseContentType(contentType);
        ec.setResponseHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");

        OutputStream out = ec.getResponseOutputStream();

        Document doc = new Document(new Rectangle(600, 800));
        PdfWriter.getInstance(doc, out);
        LineSeparator ls = new LineSeparator();
        try {
            try {
                final int smallborder = 0, mediumborder = 1, largeborder = 2;
                final int tablewidth = 105, largepadding = 10, smallpadding = 5;

                Font XLARGE_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 12, BaseColor.BLACK);
                Font LARGE_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 11, BaseColor.BLACK);
                Font LARGE_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 11, BaseColor.BLACK);
                Font MEDIUM_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 10, BaseColor.BLACK);
                Font MEDIUM_BOLD_UNDERLINE = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 10, com.itextpdf.text.Font.UNDERLINE, BaseColor.BLACK);
                Font MEDIUM_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 10, BaseColor.BLACK);
                Font SMALL_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 8, BaseColor.BLACK);
                Font SMALL_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 8, BaseColor.BLACK);
//                PdfWriter writer = PdfWriter.getInstance(doc, new FileOutputStream("E:/newGoodRequest.pdf"));
                doc.open();

                doc.open();
                Image image = Image.getInstance("C:\\Users\\ElitBook\\Desktop\\Online Requisition System For Goods and Services\\web\\MHCImages\\mhcEn2.png");
                image.scaleAbsolute(560, 200);
                PdfPTable head = new PdfPTable(1);
                head.setWidths(new float[]{105f});
                head.setWidthPercentage(105);
                LineSeparator UNDERLINE = new LineSeparator(0, 100, null, Element.ALIGN_LEFT, -5);
                PdfPCell celo = new PdfPCell();
                celo.addElement(image);
                celo.setUseVariableBorders(true);
                celo.setBorderWidth(0);

                celo.setPadding(0);

                celo.setBorderWidthRight(smallborder);
                head.addCell(celo);

                doc.add(UNDERLINE);
                doc.add(head);
                List<GoodList> rl = new GoodListDao().getinterval(startdate, enddate);

                int i = 1;
                PdfPTable bd = new PdfPTable(2);
                bd.setWidths(new float[]{75f, 80f});
                bd.setWidthPercentage(tablewidth);
                PdfPCell gr = new PdfPCell();
//                Employee empl=new EmployeeDao().getEmpId(emId);
                gr = new PdfPCell(new Paragraph("GOOD REQUISITION RAPPORT BY INTERVAL", new Font(Font.FontFamily.HELVETICA, 10)));
                gr.setPaddingTop(10);
                gr.setPaddingBottom(5);
                gr.setBorderWidth(0);
                gr.setPaddingLeft(0);

                bd.addCell(gr);

                String start = new SimpleDateFormat("yyyy-MM-dd").format(startdate);
                String end = new SimpleDateFormat("yyyy-MM-dd").format(enddate);
                gr = new PdfPCell(new Paragraph("Starting period:" + start + "                                                           Ending Period: " + end, new Font(Font.FontFamily.HELVETICA, 8)));

                gr.setPaddingTop(25);
                gr.setBorderWidth(0);
                gr.setPaddingBottom(5);
                gr.setPaddingLeft(-270);
//                gr.setPaddingLeft(smallpadding);
//                gr.setColspan(3);
                bd.addCell(gr);

                doc.add(bd);

                PdfPTable payer = new PdfPTable(7);
                payer.setWidths(new float[]{5f, 15f, 10f, 15f, 20f, 25f, 15f});
                payer.setWidthPercentage(tablewidth);

                PdfPCell celp = new PdfPCell();
                celp = new PdfPCell(new Paragraph("S/N", new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setPaddingLeft(10);
                celp.setBorderWidthLeft(largeborder);
                celp.setBorderWidth(1);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Good", new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Quantity ", new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setPaddingLeft(1);
                celp.setBorderWidth(1);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Unit/Price", new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Total Price", new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Supplier Name", new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Purchase Status", new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                for (GoodList rlist : rl) {

                    celp = new PdfPCell(new Paragraph(i + " ", SMALL_BOLD));
                    celp.setPaddingLeft(10);
                    celp.setBorderWidthLeft(largeborder);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getGood().getGoodName(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph(" " + rlist.getQuantity(), SMALL_BOLD));
                    celp.setPaddingLeft(10);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getUnitPrice(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getTotalPrice(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getSupplierName(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getPurchaseStatus(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    i++;
                }
                Employee eem = ed.retrieveUsername(logedInusername);
                celp = new PdfPCell(new Paragraph("Printed by: " + eem.getFname() + " " + eem.getLname(), new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setPaddingTop(largepadding);
                celp.setFixedHeight(50);
//celp.setPaddingLeft(10);
                celp.setColspan(3);
                celp.setBorderWidth(smallborder);
                payer.addCell(celp);
                Date d = new Date();
                String df = new SimpleDateFormat("yyyy-MM-dd").format(d);
                celp = new PdfPCell(new Paragraph("Printed on: ." + d, new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setPaddingTop(largepadding);
                celp.setFixedHeight(50);
//celp.setPaddingLeft(10);
                celp.setColspan(3);
                celp.setBorderWidth(smallborder);
                payer.addCell(celp);
                doc.add(payer);

                PdfPTable bd1 = new PdfPTable(1);
                bd.setWidths(new float[]{140f, 50f});
                bd.setWidthPercentage(tablewidth);
                PdfPCell gr1 = new PdfPCell();
                Date dff = new Date();
                String dfs = new SimpleDateFormat("yyyy-MM-dd").format(dff);
                Employee ee = ed.retrieveUsername(logedInusername);
                gr1 = new PdfPCell(new Paragraph("Printed by :" + ee.getFname() + " " + ee.getLname() + "                                                             on: " + dfs, new Font(Font.FontFamily.HELVETICA, 8)));
                gr1.setPaddingTop(largepadding);
                gr1.setPaddingBottom(20);
                gr1.setBorderWidth(0);

                bd1.addCell(gr1);

                doc.add(bd1);

//                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage( + " downloaded"));
                doc.close();
            } catch (Exception e) {
            }
        } catch (Exception e) {
        }

    }

    public void generateServiceRequiRapportbyTime() throws Exception {
        FacesContext fc = FacesContext.getCurrentInstance();
        ExternalContext ec = fc.getExternalContext();
        String fileName = " serviceRequiRapportbyTime.pdf";
        String contentType = "application/pdf";
        ec.responseReset();
        ec.setResponseContentType(contentType);
        ec.setResponseHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");

        OutputStream out = ec.getResponseOutputStream();

        Document doc = new Document(new Rectangle(600, 800));
        PdfWriter.getInstance(doc, out);
        LineSeparator ls = new LineSeparator();
        try {
            try {
                final int smallborder = 0, mediumborder = 1, largeborder = 2;
                final int tablewidth = 105, largepadding = 10, smallpadding = 5;

                Font XLARGE_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 12, BaseColor.BLACK);
                Font LARGE_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 11, BaseColor.BLACK);
                Font LARGE_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 11, BaseColor.BLACK);
                Font MEDIUM_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 10, BaseColor.BLACK);
                Font MEDIUM_BOLD_UNDERLINE = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 10, com.itextpdf.text.Font.UNDERLINE, BaseColor.BLACK);
                Font MEDIUM_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 10, BaseColor.BLACK);
                Font SMALL_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 8, BaseColor.BLACK);
                Font SMALL_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 8, BaseColor.BLACK);
//                PdfWriter writer = PdfWriter.getInstance(doc, new FileOutputStream("E:/newGoodRequest.pdf"));
                doc.open();

                doc.open();
                Image image = Image.getInstance("C:\\Users\\ElitBook\\Desktop\\Online Requisition System For Goods and Services\\web\\MHCImages\\mhcEn2.png");
                image.scaleAbsolute(560, 200);
                PdfPTable head = new PdfPTable(1);
                head.setWidths(new float[]{105f});
                head.setWidthPercentage(105);

                PdfPCell celo = new PdfPCell();
                celo.addElement(image);
                celo.setUseVariableBorders(true);
                celo.setBorderWidth(0);

                celo.setPadding(0);

                celo.setBorderWidthRight(smallborder);
                head.addCell(celo);

                doc.add(head);
                List<RequisitionServiceCartList> rl = new RequisitionServiceCartListDao().getinterval(startdate, enddate);

                int i = 1;
                PdfPTable bd = new PdfPTable(2);
                bd.setWidths(new float[]{75f, 80f});
                bd.setWidthPercentage(tablewidth);
                PdfPCell gr = new PdfPCell();
//                Employee empl=new EmployeeDao().getEmpId(emId);
                gr = new PdfPCell(new Paragraph("SERVICE REQUISITION RAPPORT BY INTERVAL", new Font(Font.FontFamily.HELVETICA, 10)));
                gr.setPaddingTop(10);
                gr.setPaddingBottom(5);
                gr.setBorderWidth(0);
                gr.setPaddingLeft(0);

                bd.addCell(gr);

                String start = new SimpleDateFormat("yyyy-MM-dd").format(startdate);
                String end = new SimpleDateFormat("yyyy-MM-dd").format(enddate);
                gr = new PdfPCell(new Paragraph("Starting period:" + start + "                                                           Ending Period: " + end, new Font(Font.FontFamily.HELVETICA, 8)));

                gr.setPaddingTop(25);
                gr.setBorderWidth(0);
                gr.setPaddingBottom(5);
                gr.setPaddingLeft(-270);
                bd.addCell(gr);

                doc.add(bd);

                PdfPTable payer = new PdfPTable(6);
                payer.setWidths(new float[]{5f, 25f, 10f, 20f, 20f, 25f});
                payer.setWidthPercentage(tablewidth);
                PdfPCell celp = new PdfPCell();
                celp = new PdfPCell(new Paragraph("S/N", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setPaddingLeft(10);
                celp.setBorderWidthLeft(largeborder);
                celp.setBorderWidth(mediumborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Service", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Quantity ", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setPaddingLeft(10);
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Unit/Price", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Total Price", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Supplier Name", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                for (RequisitionServiceCartList rlist : rl) {

                    celp = new PdfPCell(new Paragraph(i + " ", SMALL_BOLD));
                    celp.setPaddingLeft(10);
                    celp.setBorderWidthLeft(largeborder);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getServicereName(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph(" " + rlist.getQuantity(), SMALL_BOLD));
                    celp.setPaddingLeft(10);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getUnitPrice(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getTotalPrice(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getSupplierName(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    i++;
                }
                Employee eem = ed.retrieveUsername(logedInusername);
                celp = new PdfPCell(new Paragraph("Printed by: " + eem.getFname() + " " + eem.getLname(), new Font(Font.FontFamily.HELVETICA, 10)));
                celp.setPaddingTop(largepadding);
                celp.setFixedHeight(50);
//celp.setPaddingLeft(10);
                celp.setColspan(3);
                celp.setBorderWidth(smallborder);
                payer.addCell(celp);
                Date d = new Date();
                String df = new SimpleDateFormat("yyyy-MM-dd").format(d);

                celp = new PdfPCell(new Paragraph("Printed by: ." + d, new Font(Font.FontFamily.HELVETICA, 10)));
                celp.setPaddingTop(largepadding);
                celp.setFixedHeight(50);
//celp.setPaddingLeft(10);
                celp.setColspan(3);
                celp.setBorderWidth(smallborder);
                payer.addCell(celp);

                doc.add(payer);
//                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage( + " downloaded"));
                doc.close();
            } catch (Exception e) {
            }
        } catch (Exception e) {
        }
    }

    public void generateReturnRapportbyTime() throws Exception {
        FacesContext fc = FacesContext.getCurrentInstance();
        ExternalContext ec = fc.getExternalContext();
        String fileName = " goodReturnedRapportbyTime.pdf";
        String contentType = "application/pdf";
        ec.responseReset();
        ec.setResponseContentType(contentType);
        ec.setResponseHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");

        OutputStream out = ec.getResponseOutputStream();

        Document doc = new Document(new Rectangle(600, 800));
        PdfWriter.getInstance(doc, out);
        LineSeparator ls = new LineSeparator();
        try {
            try {
                final int smallborder = 0, mediumborder = 1, largeborder = 2;
                final int tablewidth = 105, largepadding = 10, smallpadding = 5;

                Font XLARGE_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 12, BaseColor.BLACK);
                Font LARGE_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 11, BaseColor.BLACK);
                Font LARGE_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 11, BaseColor.BLACK);
                Font MEDIUM_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 10, BaseColor.BLACK);
                Font MEDIUM_BOLD_UNDERLINE = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 10, com.itextpdf.text.Font.UNDERLINE, BaseColor.BLACK);
                Font MEDIUM_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 10, BaseColor.BLACK);
                Font SMALL_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 8, BaseColor.BLACK);
                Font SMALL_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 8, BaseColor.BLACK);
//                PdfWriter writer = PdfWriter.getInstance(doc, new FileOutputStream("E:/newGoodRequest.pdf"));
                doc.open();

                doc.open();
                Image image = Image.getInstance("C:\\Users\\ElitBook\\Desktop\\Online Requisition System For Goods and Services\\web\\MHCImages\\mhcEn2.png");
                image.scaleAbsolute(560, 200);
                PdfPTable head = new PdfPTable(1);
                head.setWidths(new float[]{105f});
                head.setWidthPercentage(105);

                PdfPCell celo = new PdfPCell();
                celo.addElement(image);
                celo.setUseVariableBorders(true);
                celo.setBorderWidth(0);

                celo.setPadding(0);

                celo.setBorderWidthRight(smallborder);
                head.addCell(celo);

                doc.add(head);
                List<ReturnTable> rl = new ReturnTableDao().getinterval(startdate, enddate);

                int i = 1;
                PdfPTable bd = new PdfPTable(2);
                bd.setWidths(new float[]{75f, 80f});
                bd.setWidthPercentage(tablewidth);
                PdfPCell gr = new PdfPCell();
//                Employee empl=new EmployeeDao().getEmpId(emId);
                gr = new PdfPCell(new Paragraph("GOOD RETURNED RAPPORT BY PERIOD", new Font(Font.FontFamily.HELVETICA, 10)));
                gr.setPaddingTop(10);
                gr.setPaddingBottom(5);
                gr.setBorderWidth(0);
                gr.setPaddingLeft(0);
                bd.addCell(gr);

                String start = new SimpleDateFormat("yyyy-MM-dd").format(startdate);
                String end = new SimpleDateFormat("yyyy-MM-dd").format(enddate);
                gr = new PdfPCell(new Paragraph("Starting period:" + start + "                                                           Ending Period: " + end, new Font(Font.FontFamily.HELVETICA, 8)));

                gr.setPaddingTop(25);
                gr.setBorderWidth(0);
                gr.setPaddingBottom(5);
                gr.setPaddingLeft(-267);
//                gr.setPaddingLeft(smallpadding);
//                gr.setColspan(3);
                bd.addCell(gr);

                doc.add(bd);

                PdfPTable payer = new PdfPTable(7);
                payer.setWidths(new float[]{5f, 15f, 15f, 15f, 10f, 25f, 20f});
                payer.setWidthPercentage(tablewidth);
                PdfPCell celp = new PdfPCell();
                celp = new PdfPCell(new Paragraph("S/N", new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setPaddingLeft(10);
                celp.setBorderWidthLeft(largeborder);
                celp.setBorderWidth(mediumborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Article", new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Quantity Returned ", new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setPaddingLeft(10);
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("State of Article", new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("ReturnNum", new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Returned by", new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Date", new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                for (ReturnTable rlist : rl) {

                    celp = new PdfPCell(new Paragraph(i + " ", SMALL_BOLD));
                    celp.setPaddingLeft(10);
                    celp.setBorderWidthLeft(largeborder);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getRequestcartlist().getGood().getGoodName(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph(" " + rlist.getQuantityReturned(), SMALL_BOLD));
                    celp.setPaddingLeft(10);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getStateofreturn(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getReturnCode(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getRequestcartlist().getRequestcart().getEmployee().getFname() + " " + rlist.getRequestcartlist().getRequestcart().getEmployee().getLname(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getApprovalDate(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    i++;
                }
                doc.add(payer);
                PdfPTable bd1 = new PdfPTable(1);
                bd.setWidths(new float[]{140f, 50f});
                bd.setWidthPercentage(tablewidth);
                PdfPCell gr1 = new PdfPCell();
                Date df = new Date();
                String dfs = new SimpleDateFormat("yyyy-MM-dd").format(df);
                Employee ee = ed.retrieveUsername(logedInusername);
                gr1 = new PdfPCell(new Paragraph("Printed by :" + ee.getFname() + " " + ee.getLname() + "                                                             on: " + dfs, new Font(Font.FontFamily.HELVETICA, 8)));
                gr1.setPaddingTop(largepadding);
//                gr1.setPaddingTop(30);
                gr1.setBorderWidth(0);

                bd1.addCell(gr1);

                doc.add(bd1);

//                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage( + " downloaded"));
                doc.close();
            } catch (Exception e) {
            }
        } catch (Exception e) {
        }
    }

    public void generateReturnRapportbyApplicant() throws Exception {

        FacesContext fc = FacesContext.getCurrentInstance();
        ExternalContext ec = fc.getExternalContext();
        String fileName = " goodReturnedRapportbyApplicant.pdf";
        String contentType = "application/pdf";
        ec.responseReset();
        ec.setResponseContentType(contentType);
        ec.setResponseHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");

        OutputStream out = ec.getResponseOutputStream();

        Document doc = new Document(new Rectangle(600, 800));
        PdfWriter.getInstance(doc, out);
        LineSeparator ls = new LineSeparator();
        try {
            try {
                final int smallborder = 0, mediumborder = 1, largeborder = 2;
                final int tablewidth = 105, largepadding = 10, smallpadding = 5;

                Font XLARGE_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 12, BaseColor.BLACK);
                Font LARGE_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 11, BaseColor.BLACK);
                Font LARGE_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 11, BaseColor.BLACK);
                Font MEDIUM_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 10, BaseColor.BLACK);
                Font MEDIUM_BOLD_UNDERLINE = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 10, com.itextpdf.text.Font.UNDERLINE, BaseColor.BLACK);
                Font MEDIUM_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 10, BaseColor.BLACK);
                Font SMALL_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 8, BaseColor.BLACK);
                Font SMALL_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 8, BaseColor.BLACK);
//                PdfWriter writer = PdfWriter.getInstance(doc, new FileOutputStream("E:/newGoodRequest.pdf"));
                doc.open();

                doc.open();
                Image image = Image.getInstance("C:\\Users\\ElitBook\\Desktop\\Online Requisition System For Goods and Services\\web\\MHCImages\\mhcEn2.png");
                image.scaleAbsolute(560, 200);
                PdfPTable head = new PdfPTable(1);
                head.setWidths(new float[]{105f});
                head.setWidthPercentage(105);

                PdfPCell celo = new PdfPCell();
                celo.addElement(image);
                celo.setUseVariableBorders(true);
                celo.setBorderWidth(0);

                celo.setPadding(0);

                celo.setBorderWidthRight(smallborder);
                head.addCell(celo);

                doc.add(head);
                List<ReturnTable> rl = new ReturnTableDao().getallbyApplicant(emId);

                int i = 1;
                PdfPTable bd = new PdfPTable(2);
                bd.setWidths(new float[]{140f, 50f});
                bd.setWidthPercentage(tablewidth);
                PdfPCell gr = new PdfPCell();

                gr = new PdfPCell(new Paragraph("RAPPORT OF RETURN BY A STAFF ", new Font(Font.FontFamily.HELVETICA, 8)));
                gr.setPaddingTop(largepadding);
                gr.setPaddingBottom(20);
                gr.setBorderWidth(0);

                bd.addCell(gr);
                Employee empl = new EmployeeDao().getEmpId(emId);
                gr = new PdfPCell(new Paragraph("" + empl.getFname() + " " + empl.getLname() + "                                               Department: " + empl.getDepartment().getDeptName(), SMALL_BOLD));

                gr.setBorderWidth(0);

                gr.setPaddingTop(8);

                bd.addCell(gr);

                doc.add(bd);

                PdfPTable payer = new PdfPTable(6);
                payer.setWidths(new float[]{5f, 25f, 15f, 25f, 20f, 15f});
                payer.setWidthPercentage(tablewidth);
                PdfPCell celp = new PdfPCell();
                celp = new PdfPCell(new Paragraph("S/N", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setPaddingLeft(10);
                celp.setBorderWidthLeft(largeborder);
                celp.setBorderWidth(mediumborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Article", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Quantity Returned ", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setPaddingLeft(10);
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("State of Article", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("ReturnNum", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Date", new Font(Font.FontFamily.HELVETICA, 8)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                for (ReturnTable rlist : rl) {

                    celp = new PdfPCell(new Paragraph(i + " ", SMALL_BOLD));
                    celp.setPaddingLeft(10);
                    celp.setBorderWidthLeft(largeborder);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getRequestcartlist().getGood().getGoodName(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph(" " + rlist.getQuantityReturned(), SMALL_BOLD));
                    celp.setPaddingLeft(10);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getStateofreturn(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getReturnCode(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getApprovalDate(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    i++;
                }
                Employee eem = ed.retrieveUsername(logedInusername);
                celp = new PdfPCell(new Paragraph("Printed by: ." + eem.getFname() + " " + eem.getLname(), SMALL_BOLD));
                celp.setPaddingTop(largepadding);
                celp.setFixedHeight(50);
//celp.setPaddingLeft(10);
                celp.setColspan(3);
                celp.setBorderWidth(smallborder);
                payer.addCell(celp);

                doc.add(payer);

                PdfPTable bd1 = new PdfPTable(1);
                bd.setWidths(new float[]{140f, 50f});
                bd.setWidthPercentage(tablewidth);
                PdfPCell gr1 = new PdfPCell();
                Date df = new Date();
                String dfs = new SimpleDateFormat("yyyy-MM-dd").format(df);
                Employee ee = ed.retrieveUsername(logedInusername);
                gr1 = new PdfPCell(new Paragraph("Printed by :" + ee.getFname() + " " + ee.getLname() + "                                                             on: " + dfs, new Font(Font.FontFamily.HELVETICA, 8)));
                gr1.setPaddingTop(largepadding);
                gr1.setPaddingBottom(20);
                gr1.setBorderWidth(0);

                bd1.addCell(gr1);
                doc.add(bd1);
//                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage( + " downloaded"));
                doc.close();
            } catch (Exception e) {
            }
        } catch (Exception e) {
        }
    }

    public void rapportAfterGoodRequisition() throws Exception {
        FacesContext fc = FacesContext.getCurrentInstance();
        ExternalContext ec = fc.getExternalContext();
        String fileName = " rapportGoodRequisition.pdf";
        String contentType = "application/pdf";
        ec.responseReset();
        ec.setResponseContentType(contentType);
        ec.setResponseHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");

        OutputStream out = ec.getResponseOutputStream();

        Document doc = new Document(new Rectangle(600, 800));
        PdfWriter.getInstance(doc, out);
        LineSeparator ls = new LineSeparator();

        try {

            try {
                final int smallborder = 0, mediumborder = 1, largeborder = 2;
                final int tablewidth = 105, largepadding = 10, smallpadding = 5;

                Font XLARGE_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 12, BaseColor.BLACK);
                Font LARGE_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 11, BaseColor.BLACK);
                Font LARGE_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 11, BaseColor.BLACK);
                Font MEDIUM_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 10, BaseColor.BLACK);
                Font MEDIUM_BOLD_UNDERLINE = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 10, com.itextpdf.text.Font.UNDERLINE, BaseColor.BLACK);
                Font MEDIUM_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 10, BaseColor.BLACK);
                Font SMALL_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 8, BaseColor.BLACK);
                Font SMALL_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 8, BaseColor.BLACK);

                doc.open();
                Image image = Image.getInstance("C:\\Users\\ElitBook\\Desktop\\Online Requisition System For Goods and Services\\web\\MHCImages\\mhcEn2.png");
                image.scaleAbsolute(560, 200);
                PdfPTable head = new PdfPTable(1);
                head.setWidths(new float[]{105f});
                head.setWidthPercentage(105);

                //head.writeSelectedRows(0, -1, 10, head.getTotalHeight() + 590, writer.getDirectContent());
                PdfPCell celo = new PdfPCell();
                celo.addElement(image);
                celo.setUseVariableBorders(true);
                celo.setBorderWidth(0);

                celo.setPadding(0);

                celo.setBorderWidthRight(smallborder);
                head.addCell(celo);

                doc.add(head);
                List<GoodList> allreque = new GoodListDao().getAllGoodListInfoBasedRequeCode(rco);
                int i = 1;
                PdfPTable bd = new PdfPTable(3);
                bd.setWidths(new float[]{50f, 65f, 30f});
                bd.setWidthPercentage(tablewidth);
                PdfPCell gr = new PdfPCell();
//              gr = new PdfPCell(new Paragraph("Promoting freedom, responsibility and professionalism of media ",SMALL_BOLD));
//gr.setPaddingTop(largepadding);
//gr.setPaddingBottom(5);
////gr.setPaddingLeft(smallpadding);
//gr.setBorderWidth(0);
//gr.setBorderWidthBottom(largeborder);
//gr.setColspan(2);
//     bd.addCell(gr);
//      gr = new PdfPCell(new Paragraph(" ",SMALL_BOLD));
//gr.setPaddingTop(largepadding);
//gr.setPaddingBottom(10);
//gr.setPaddingLeft(smallpadding);
//gr.setBorderWidth(0);
//     bd.addCell(gr);

                gr = new PdfPCell(new Paragraph(" ", SMALL_BOLD));
                gr.setPaddingTop(largepadding);
                gr.setPaddingBottom(20);
                gr.setBorderWidth(0);

                RequisitionCart r = new RequisitionCartDao().geRequiCartCode(rco);
                bd.addCell(gr);
                gr = new PdfPCell(new Paragraph("GOOD REQUISITION NO: " + r.getRequisitionNum(), SMALL_BOLD));
                gr.setPaddingTop(largepadding);
//gr.setPaddingLeft(smallpadding);
                gr.setBorderWidth(0);
                gr.setColspan(2);

                bd.addCell(gr);

                gr = new PdfPCell(new Paragraph("DEPARTMENT: " + r.getEmployee().getDepartment().getDeptName(), SMALL_BOLD));
//gr.setPaddingTop(largepadding);
//gr.setPaddingLeft(smallpadding);
                gr.setBorderWidth(0);
                gr.setPaddingBottom(10);
                gr.setColspan(3);
//gr.setBorderWidth(mediumborder);
                bd.addCell(gr);
                gr = new PdfPCell(new Paragraph("Date:" + r.getRequisitionDate(), SMALL_BOLD));
                gr.setPaddingTop(largepadding);
//gr.setPaddingLeft(smallpadding);
                gr.setBorderWidthBottom(largeborder);

                gr.setPaddingBottom(20);
                gr.setColspan(3);
                gr.setBorderWidth(0);
                bd.addCell(gr);

                doc.add(bd);

                PdfPTable payer = new PdfPTable(6);
                payer.setWidths(new float[]{5f, 20f, 20f, 20f, 20f, 20f});
                payer.setWidthPercentage(tablewidth);
                PdfPCell celp = new PdfPCell();
                celp = new PdfPCell(new Paragraph("S/N", SMALL_BOLD));
                celp.setPaddingLeft(10);
//celp.setPaddingTop(largepadding);
                celp.setBorderWidthLeft(largeborder);
//celp.setBorderWidthTop(smallborder);
                celp.setBorderWidth(mediumborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Item", SMALL_NORMAL));
                celp.setBorderWidthTop(smallborder);//celp.setPaddingTop(largepadding);
//celp.setBorderWidthRight(largeborder);
                celp.setBorderWidth(mediumborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Quantity ", SMALL_BOLD));
                celp.setPaddingLeft(10);
                celp.setBorderWidthTop(smallborder);
                celp.setBorderWidth(mediumborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Unit Price", SMALL_NORMAL));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Total", SMALL_NORMAL));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Supplier Name", SMALL_NORMAL));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);
                for (GoodList rlist : allreque) {

                    //   for(int i=1;i<10;i++){
                    celp = new PdfPCell(new Paragraph(i + " ", SMALL_BOLD));
                    celp.setPaddingLeft(10);
                    celp.setBorderWidthLeft(largeborder);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);
                    celp = new PdfPCell(new Paragraph("" + rlist.getGood().getGoodName(), SMALL_NORMAL));

                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph(" " + rlist.getQuantity(), SMALL_BOLD));
                    celp.setPaddingLeft(10);
//celp.setBorderWidthLeft(largeborder);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setPaddingBottom(10);
//celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);
                    celp = new PdfPCell(new Paragraph("" + rlist.getUnitPrice(), SMALL_NORMAL));
//celp.setBorderWidthTop(smallborder);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);
                    celp = new PdfPCell(new Paragraph("" + rlist.getTotalPrice(), SMALL_NORMAL));
//celp.setBorderWidthTop(smallborder);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);
                    celp = new PdfPCell(new Paragraph("" + rlist.getSupplierName(), SMALL_NORMAL));
//celp.setBorderWidthTop(smallborder);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    i++;
                }

                celp = new PdfPCell(new Paragraph("Received by: ." + r.getEmployee().getFname() + " " + r.getEmployee().getLname(), SMALL_BOLD));
                celp.setPaddingTop(largepadding);
                celp.setFixedHeight(50);
//celp.setPaddingLeft(10);
                celp.setColspan(3);
                celp.setBorderWidth(smallborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("", SMALL_BOLD));
                celp.setPaddingTop(largepadding);
                celp.setFixedHeight(50);
                celp.setPaddingLeft(10);
                celp.setColspan(3);
                celp.setBorderWidth(smallborder);
                payer.addCell(celp);
                doc.add(payer);
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(r.getRequisitionNum() + " downloaded"));
                doc.close();
            } catch (Exception e) {

            }

        } catch (Exception ex) {
        }

    }

    public void rapportAfterRequestConfirm() throws Exception {
        FacesContext fc = FacesContext.getCurrentInstance();
        ExternalContext ec = fc.getExternalContext();
        String fileName = " rapportAfterConfirm.pdf";
        String contentType = "application/pdf";
        ec.responseReset();
        ec.setResponseContentType(contentType);
        ec.setResponseHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");

        OutputStream out = ec.getResponseOutputStream();

        Document doc = new Document(new Rectangle(600, 800));
        PdfWriter.getInstance(doc, out);
        LineSeparator ls = new LineSeparator();

        try {
            try {
                final int smallborder = 0, mediumborder = 1, largeborder = 2;
                final int tablewidth = 105, largepadding = 10, smallpadding = 5;

                Font XLARGE_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 12, BaseColor.BLACK);
                Font LARGE_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 11, BaseColor.BLACK);
                Font LARGE_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 11, BaseColor.BLACK);
                Font MEDIUM_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 10, BaseColor.BLACK);
                Font MEDIUM_BOLD_UNDERLINE = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 10, com.itextpdf.text.Font.UNDERLINE, BaseColor.BLACK);
                Font MEDIUM_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 10, BaseColor.BLACK);
                Font SMALL_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 8, BaseColor.BLACK);
                Font SMALL_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 8, BaseColor.BLACK);
//                PdfWriter writer = PdfWriter.getInstance(doc, new FileOutputStream("E:/newGoodRequest.pdf"));
                doc.open();

                doc.open();
                Image image = Image.getInstance("C:\\Users\\ElitBook\\Desktop\\Online Requisition System For Goods and Services\\web\\MHCImages\\mhcEn2.png");
                image.scaleAbsolute(560, 200);
                PdfPTable head = new PdfPTable(1);
                head.setWidths(new float[]{105f});
                head.setWidthPercentage(105);

                PdfPCell celo = new PdfPCell();
                celo.addElement(image);
                celo.setUseVariableBorders(true);
                celo.setBorderWidth(0);

                celo.setPadding(0);

                celo.setBorderWidthRight(smallborder);
                head.addCell(celo);

                doc.add(head);
                List<RequestCartList> rl = new RequestCartListDao().getAllRequestInfoBasedRequeCode(id);

                int i = 1;
                PdfPTable bd = new PdfPTable(3);
//                bd.setWidths(new float[]{65f, 30f});
                bd.setWidths(new float[]{120f, 40f, 65f});
                bd.setWidthPercentage(tablewidth);
                PdfPCell gr = new PdfPCell();

                gr = new PdfPCell(new Paragraph("STOCK OUT REQUEST RAPPORT", new Font(Font.FontFamily.HELVETICA, 10)));
                gr.setPaddingTop(10);
                gr.setPaddingBottom(5);
                gr.setBorderWidth(0);
                gr.setPaddingLeft(120);

                bd.addCell(gr);

                RequestCart rc = new RequestCartDao().geRequestCartCode(id);
                gr = new PdfPCell(new Paragraph("STOCK OUT BILL NO :" + rc.getRequestCode(), new Font(Font.FontFamily.HELVETICA, 8)));
                gr.setPaddingTop(40);
                gr.setPaddingBottom(5);
                gr.setBorderWidth(0);
                gr.setPaddingLeft(-295);

                bd.addCell(gr);

                gr = new PdfPCell(new Paragraph("DEPARTMENT: " + rc.getEmployee().getDepartment().getDeptName(), new Font(Font.FontFamily.HELVETICA, 8)));

                gr.setPaddingTop(25);
                gr.setBorderWidth(0);
                gr.setPaddingBottom(5);
                gr.setPaddingLeft(-392);
                bd.addCell(gr);

                gr = new PdfPCell(new Paragraph("Printed on : " + rc.getEmployee().getDepartment().getDeptName(), new Font(Font.FontFamily.HELVETICA, 8)));

                gr.setPaddingTop(25);
                gr.setBorderWidth(0);
                gr.setPaddingBottom(5);
                gr.setPaddingLeft(-370);
                bd.addCell(gr);

                doc.add(bd);

                PdfPTable payer = new PdfPTable(4);
                payer.setWidths(new float[]{10f, 45f, 50f, 25f});
                payer.setWidthPercentage(tablewidth);
                PdfPCell celp = new PdfPCell();
                celp = new PdfPCell(new Paragraph("S/N", new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setPaddingLeft(10);
                celp.setBorderWidthLeft(largeborder);
                celp.setBorderWidth(mediumborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Article", new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setBorderWidthTop(mediumborder);
                celp.setBorderWidth(mediumborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Quantity Requested", new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Quantity Received ", new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setPaddingLeft(10);
                celp.setBorderWidthTop(mediumborder);
                celp.setBorderWidth(mediumborder);
                payer.addCell(celp);

//                celp = new PdfPCell(new Paragraph("RequestBillNo", SMALL_NORMAL));
//                celp.setBorderWidth(mediumborder);
//                celp.setBorderWidthRight(largeborder);
//                payer.addCell(celp);
                for (RequestCartList rlist : rl) {

                    celp = new PdfPCell(new Paragraph(i + " ", SMALL_BOLD));
                    celp.setPaddingLeft(10);
                    celp.setBorderWidthLeft(largeborder);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getGood().getGoodName(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph(" " + rlist.getQuantityrequested(), SMALL_BOLD));
                    celp.setPaddingLeft(10);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getQuantityreceived(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

//                    celp = new PdfPCell(new Paragraph("" + rlist.getRequestcart().getRequestCode(), SMALL_NORMAL));
//                    celp.setBorderWidth(mediumborder);
//                    celp.setBorderWidthBottom(mediumborder);
//                    celp.setBorderWidthRight(largeborder);
//                    celp.setPaddingBottom(10);
//                    payer.addCell(celp);
                    i++;
                }
                Employee e = new EmployeeDao().retrieveUsername(logedInusername);
                RequestCart rq = new RequestCartDao().geRequestCartCode(id);
                celp = new PdfPCell(new Paragraph("Given by: ." + e.getFname() + " " + e.getLname(), new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setPaddingTop(largepadding);
                celp.setFixedHeight(50);
//celp.setPaddingLeft(10);
                celp.setColspan(3);
                celp.setBorderWidth(smallborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Received by: ." + rq.getEmployee().getFname() + " " + rq.getEmployee().getLname(), new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setPaddingTop(largepadding);
//                celp.setPaddingLeft(smallpadding);
//                celp.setFixedHeight(50);
                celp.setPaddingLeft(10);
                celp.setColspan(4);
                celp.setBorderWidth(smallborder);
                payer.addCell(celp);

                Date d = new Date();
                String dfn = new SimpleDateFormat("yyyy-MM-dd").format(d);
                celp = new PdfPCell(new Paragraph("Printed on " + dfn, new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setPaddingTop(largepadding);
                celp.setFixedHeight(50);
//celp.setPaddingLeft(10);
                celp.setColspan(4);
                celp.setBorderWidth(smallborder);
                payer.addCell(celp);

                doc.add(payer);
//                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage( + " downloaded"));
                doc.close();
            } catch (Exception e) {
            }
        } catch (Exception e) {
        }
    }

    public void generateRapportbyApplicant() throws Exception {

        FacesContext fc = FacesContext.getCurrentInstance();
        ExternalContext ec = fc.getExternalContext();
        String fileName = " goodRequestRapportApplicant.pdf";
        String contentType = "application/pdf";
        ec.responseReset();
        ec.setResponseContentType(contentType);
        ec.setResponseHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");

        OutputStream out = ec.getResponseOutputStream();

        Document doc = new Document(new Rectangle(600, 800));
        PdfWriter.getInstance(doc, out);
        LineSeparator ls = new LineSeparator();
        try {
            try {
                final int smallborder = 0, mediumborder = 1, largeborder = 2;
                final int tablewidth = 105, largepadding = 10, smallpadding = 5;

                Font XLARGE_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 12, BaseColor.BLACK);
                Font LARGE_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 11, BaseColor.BLACK);
                Font LARGE_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 11, BaseColor.BLACK);
                Font MEDIUM_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 10, BaseColor.BLACK);
                Font MEDIUM_BOLD_UNDERLINE = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 10, com.itextpdf.text.Font.UNDERLINE, BaseColor.BLACK);
                Font MEDIUM_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 10, BaseColor.BLACK);
                Font SMALL_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 8, BaseColor.BLACK);
                Font SMALL_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 8, BaseColor.BLACK);
//                PdfWriter writer = PdfWriter.getInstance(doc, new FileOutputStream("E:/newGoodRequest.pdf"));
                doc.open();

                doc.open();
                Image image = Image.getInstance("C:\\Users\\ElitBook\\Desktop\\Online Requisition System For Goods and Services\\web\\MHCImages\\mhcEn2.png");
                image.scaleAbsolute(560, 200);
                PdfPTable head = new PdfPTable(1);
                head.setWidths(new float[]{105f});
                head.setWidthPercentage(105);

                PdfPCell celo = new PdfPCell();
                celo.addElement(image);
                celo.setUseVariableBorders(true);
                celo.setBorderWidth(0);

                celo.setPadding(0);

                celo.setBorderWidthRight(smallborder);
                head.addCell(celo);

                doc.add(head);
                List<RequestCartList> rl = new RequestCartListDao().getApprovedRequestbyApplicant(emId);

                int i = 1;
                PdfPTable bd = new PdfPTable(3);
                bd.setWidths(new float[]{100f, 65f, 30f});
                bd.setWidthPercentage(tablewidth);
                PdfPCell gr = new PdfPCell();

                gr = new PdfPCell(new Paragraph(" RAPPORT OF REQUEST FOR A SINGLE STAFF", new Font(Font.FontFamily.HELVETICA, 10)));
                gr.setPaddingTop(largepadding);
                gr.setPaddingBottom(20);
                gr.setBorderWidth(0);

                Employee e = new EmployeeDao().retrieveUsername(logedInusername);
                Employee ee = new EmployeeDao().getEmpId(emId);
                bd.addCell(gr);
                gr = new PdfPCell(new Paragraph("" + ee.getFname() + " " + ee.getLname(), SMALL_BOLD));
                gr.setPaddingTop(largepadding);
//gr.setPaddingLeft(smallpadding);
                gr.setBorderWidth(0);
                gr.setColspan(2);

                bd.addCell(gr);

                gr = new PdfPCell(new Paragraph("DEPARTMENT: " + ee.getDepartment().getDeptName(), new Font(Font.FontFamily.HELVETICA, 8)));

                gr.setBorderWidth(0);
//                gr.setPaddingBottom(-5);
                gr.setPaddingTop(-10);
                gr.setPaddingLeft(275);
                gr.setColspan(3);
                bd.addCell(gr);

                doc.add(bd);

                PdfPTable payer = new PdfPTable(7);
                payer.setWidths(new float[]{5f, 15f, 15f, 10f, 15f, 20f,25f});
                payer.setWidthPercentage(tablewidth);
                PdfPCell celp = new PdfPCell();
                celp = new PdfPCell(new Paragraph("S/N", new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setPaddingLeft(10);
                celp.setBorderWidthLeft(largeborder);
                celp.setBorderWidth(mediumborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Article", new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Quantity Requested", new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Quantity Received ", new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setPaddingLeft(10);
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("RequestBillNo", new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Date", new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);
                
                celp = new PdfPCell(new Paragraph("Remarks", new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);

                for (RequestCartList rlist : rl) {

                    celp = new PdfPCell(new Paragraph(i + " ", SMALL_BOLD));
                    celp.setPaddingLeft(10);
                    celp.setBorderWidthLeft(largeborder);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getGood().getGoodName(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph(" " + rlist.getQuantityrequested(), SMALL_BOLD));
                    celp.setPaddingLeft(10);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getQuantityreceived(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph("" + rlist.getRequestcart().getRequestCode(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);
                    celp = new PdfPCell(new Paragraph("" + rlist.getRequestcart().getRequestDateMade(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);
                    
                    
                    celp = new PdfPCell(new Paragraph("" + rlist.getRequestcart().getDeptComment(), SMALL_NORMAL));
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    i++;
                }
                Employee eem = ed.retrieveUsername(logedInusername);
                celp = new PdfPCell(new Paragraph("Printed by: ." + eem.getFname() + " " + eem.getLname(), new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setPaddingTop(largepadding);
                celp.setFixedHeight(50);
//celp.setPaddingLeft(10);
                celp.setColspan(3);
                celp.setBorderWidth(smallborder);
                payer.addCell(celp);
//                 Employee eem = ed.retrieveUsername(logedInusername);
                Date prd = new Date();
                String psf = new SimpleDateFormat("yyyy-MM-dd").format(prd);
                celp = new PdfPCell(new Paragraph("On." + psf, new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setPaddingTop(largepadding);
//                celp.setPaddingLeft(300);
                celp.setFixedHeight(50);
//celp.setPaddingLeft(10);
                celp.setColspan(3);
                celp.setBorderWidth(smallborder);
                payer.addCell(celp);
                
                Employee eem1 = ed.retrieveUsername(logedInusername);
                celp = new PdfPCell(new Paragraph("", new Font(Font.FontFamily.HELVETICA, 7)));
                celp.setPaddingTop(largepadding);
                celp.setFixedHeight(50);
//celp.setPaddingLeft(10);
                celp.setColspan(3);
                celp.setBorderWidth(smallborder);
                payer.addCell(celp);

                doc.add(payer);
//                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage( + " downloaded"));
                doc.close();
            } catch (Exception e) {
            }
        } catch (Exception e) {
        }
    }

    public void generateApprovedServiceRequisition(String requiNumber) {

        Document doc = new Document(new Rectangle(600, 800));
        try {

            try {
                final int smallborder = 0, mediumborder = 1, largeborder = 2;
                final int tablewidth = 105, largepadding = 10, smallpadding = 5;

                Font XLARGE_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 12, BaseColor.BLACK);
                Font LARGE_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 11, BaseColor.BLACK);
                Font LARGE_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 11, BaseColor.BLACK);
                Font MEDIUM_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 10, BaseColor.BLACK);
                Font MEDIUM_BOLD_UNDERLINE = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 10, com.itextpdf.text.Font.UNDERLINE, BaseColor.BLACK);
                Font MEDIUM_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 10, BaseColor.BLACK);
                Font SMALL_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 8, BaseColor.BLACK);
                Font SMALL_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 8, BaseColor.BLACK);
                PdfWriter writer = PdfWriter.getInstance(doc, new FileOutputStream("E:/report11.pdf"));
                doc.open();
                Image image = Image.getInstance("C:\\Users\\ElitBook\\Desktop\\Online Requisition System For Goods and Services\\web\\MHCImages\\mhcEn2.png");
                image.scaleAbsolute(560, 200);
                PdfPTable head = new PdfPTable(1);
                head.setWidths(new float[]{105f});
                head.setWidthPercentage(105);

                //head.writeSelectedRows(0, -1, 10, head.getTotalHeight() + 590, writer.getDirectContent());
                PdfPCell celo = new PdfPCell();
                celo.addElement(image);
                celo.setUseVariableBorders(true);
                celo.setBorderWidth(0);

                celo.setPadding(0);

                celo.setBorderWidthRight(smallborder);
                head.addCell(celo);

                doc.add(head);
                List<RequisitionServiceCartList> allreque = new RequisitionServiceCartListDao().getAllRequisitionServiceInfoBasedRequeCode(requiNumber);
                int i = 1;
                PdfPTable bd = new PdfPTable(3);
                bd.setWidths(new float[]{50f, 65f, 30f});
                bd.setWidthPercentage(tablewidth);
                PdfPCell gr = new PdfPCell();
//              gr = new PdfPCell(new Paragraph("Promoting freedom, responsibility and professionalism of media ",SMALL_BOLD));
//gr.setPaddingTop(largepadding);
//gr.setPaddingBottom(5);
////gr.setPaddingLeft(smallpadding);
//gr.setBorderWidth(0);
//gr.setBorderWidthBottom(largeborder);
//gr.setColspan(2);
//     bd.addCell(gr);
//      gr = new PdfPCell(new Paragraph(" ",SMALL_BOLD));
//gr.setPaddingTop(largepadding);
//gr.setPaddingBottom(10);
//gr.setPaddingLeft(smallpadding);
//gr.setBorderWidth(0);
//     bd.addCell(gr);

                gr = new PdfPCell(new Paragraph(" ", SMALL_BOLD));
                gr.setPaddingTop(largepadding);
                gr.setPaddingBottom(20);
                gr.setBorderWidth(0);

                RequisitionServiceCart r = new RequisitionServiceCartDao().getCode(requiNumber);
                bd.addCell(gr);
                gr = new PdfPCell(new Paragraph("REQUISITION  NO: " + r.getRequiServNum(), SMALL_BOLD));
                gr.setPaddingTop(largepadding);
//gr.setPaddingLeft(smallpadding);
                gr.setBorderWidth(0);
                gr.setColspan(2);

                bd.addCell(gr);

                gr = new PdfPCell(new Paragraph("DEPARTMENT: " + r.getEmployee().getDepartment().getDeptName(), SMALL_BOLD));
//gr.setPaddingTop(largepadding);
//gr.setPaddingLeft(smallpadding);
                gr.setBorderWidth(0);
                gr.setPaddingBottom(10);
                gr.setColspan(3);
//gr.setBorderWidth(mediumborder);
                bd.addCell(gr);
                gr = new PdfPCell(new Paragraph("Date:" + r.getRequisitionDate(), SMALL_BOLD));
                gr.setPaddingTop(largepadding);
//gr.setPaddingLeft(smallpadding);
                gr.setBorderWidthBottom(largeborder);

                gr.setPaddingBottom(20);
                gr.setColspan(3);
                gr.setBorderWidth(0);
                bd.addCell(gr);

                doc.add(bd);

                PdfPTable payer = new PdfPTable(6);
                payer.setWidths(new float[]{5f, 20f, 20f, 20f, 20f, 20f});
                payer.setWidthPercentage(tablewidth);
                PdfPCell celp = new PdfPCell();
                celp = new PdfPCell(new Paragraph("S/N", SMALL_BOLD));
                celp.setPaddingLeft(10);
//celp.setPaddingTop(largepadding);
                celp.setBorderWidthLeft(largeborder);
//celp.setBorderWidthTop(smallborder);
                celp.setBorderWidth(mediumborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Item SP", SMALL_NORMAL));
                celp.setBorderWidthTop(smallborder);
//celp.setPaddingTop(largepadding);
//celp.setBorderWidthRight(largeborder);
                celp.setBorderWidth(mediumborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Quantity ", SMALL_BOLD));
                celp.setPaddingLeft(10);
                celp.setBorderWidthTop(smallborder);
                celp.setBorderWidth(mediumborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Unit Price", SMALL_NORMAL));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Total", SMALL_NORMAL));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Supplier Name", SMALL_NORMAL));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);
                for (RequisitionServiceCartList rlist : allreque) {

                    //   for(int i=1;i<10;i++){
                    celp = new PdfPCell(new Paragraph(i + " ", SMALL_BOLD));
                    celp.setPaddingLeft(10);
                    celp.setBorderWidthLeft(largeborder);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);
                    celp = new PdfPCell(new Paragraph("" + rlist.getServicereName(), SMALL_NORMAL));

                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph(" " + rlist.getQuantity(), SMALL_BOLD));
                    celp.setPaddingLeft(10);
//celp.setBorderWidthLeft(largeborder);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setPaddingBottom(10);
//celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);
                    celp = new PdfPCell(new Paragraph("" + rlist.getUnitPrice(), SMALL_NORMAL));
//celp.setBorderWidthTop(smallborder);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);
                    celp = new PdfPCell(new Paragraph("" + rlist.getTotalPrice(), SMALL_NORMAL));
//celp.setBorderWidthTop(smallborder);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);
                    celp = new PdfPCell(new Paragraph("" + rlist.getSupplierName(), SMALL_NORMAL));
//celp.setBorderWidthTop(smallborder);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    i++;
                }

                celp = new PdfPCell(new Paragraph("Prepared by: ." + r.getEmployee().getFname() + " " + r.getEmployee().getLname(), SMALL_BOLD));
                celp.setPaddingTop(largepadding);
                celp.setFixedHeight(50);
//celp.setPaddingLeft(10);
                celp.setColspan(3);
                celp.setBorderWidth(smallborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Approved by: ." + r.getLogisticApprovalName(), SMALL_BOLD));
                celp.setPaddingTop(largepadding);
                celp.setFixedHeight(50);
//celp.setPaddingLeft(10);
                celp.setColspan(3);
                celp.setBorderWidth(smallborder);
                payer.addCell(celp);
                doc.add(payer);
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(r.getRequiServNum() + " downloaded"));
                doc.close();
            } catch (Exception e) {

            }

        } catch (Exception ex) {
        }

    }

    public void approvedServiceRequiRapport() throws Exception {

        FacesContext fc = FacesContext.getCurrentInstance();
        ExternalContext ec = fc.getExternalContext();
        String fileName = " rapportServiceRequisition.pdf";
        String contentType = "application/pdf";
        ec.responseReset();
        ec.setResponseContentType(contentType);
        ec.setResponseHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");

        OutputStream out = ec.getResponseOutputStream();

        Document doc = new Document(new Rectangle(600, 800));
        PdfWriter.getInstance(doc, out);
        LineSeparator ls = new LineSeparator();
        try {

            try {
                final int smallborder = 0, mediumborder = 1, largeborder = 2;
                final int tablewidth = 105, largepadding = 10, smallpadding = 5;

                Font XLARGE_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 12, BaseColor.BLACK);
                Font LARGE_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 11, BaseColor.BLACK);
                Font LARGE_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 11, BaseColor.BLACK);
                Font MEDIUM_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 10, BaseColor.BLACK);
                Font MEDIUM_BOLD_UNDERLINE = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 10, com.itextpdf.text.Font.UNDERLINE, BaseColor.BLACK);
                Font MEDIUM_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 10, BaseColor.BLACK);
                Font SMALL_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 8, BaseColor.BLACK);
                Font SMALL_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 8, BaseColor.BLACK);
//                PdfWriter writer = PdfWriter.getInstance(doc, new FileOutputStream("E:/report11.pdf"));
                doc.open();
                Image image = Image.getInstance("C:\\Users\\ElitBook\\Desktop\\Online Requisition System For Goods and Services\\web\\MHCImages\\mhcEn2.png");
                image.scaleAbsolute(560, 200);
                PdfPTable head = new PdfPTable(1);
                head.setWidths(new float[]{105f});
                head.setWidthPercentage(105);

                //head.writeSelectedRows(0, -1, 10, head.getTotalHeight() + 590, writer.getDirectContent());
                PdfPCell celo = new PdfPCell();
                celo.addElement(image);
                celo.setUseVariableBorders(true);
                celo.setBorderWidth(0);

                celo.setPadding(0);

                celo.setBorderWidthRight(smallborder);
                head.addCell(celo);

                doc.add(head);
                List<RequisitionServiceCartList> allreque = new RequisitionServiceCartListDao().getAllRequisitionServiceInfoBasedRequeCode(ha);
                int i = 1;
                PdfPTable bd = new PdfPTable(3);
                bd.setWidths(new float[]{50f, 65f, 30f});
                bd.setWidthPercentage(tablewidth);
                PdfPCell gr = new PdfPCell();
//              gr = new PdfPCell(new Paragraph("Promoting freedom, responsibility and professionalism of media ",SMALL_BOLD));
//gr.setPaddingTop(largepadding);
//gr.setPaddingBottom(5);
////gr.setPaddingLeft(smallpadding);
//gr.setBorderWidth(0);
//gr.setBorderWidthBottom(largeborder);
//gr.setColspan(2);
//     bd.addCell(gr);
//      gr = new PdfPCell(new Paragraph(" ",SMALL_BOLD));
//gr.setPaddingTop(largepadding);
//gr.setPaddingBottom(10);
//gr.setPaddingLeft(smallpadding);
//gr.setBorderWidth(0);
//     bd.addCell(gr);

                gr = new PdfPCell(new Paragraph(" ", SMALL_BOLD));
                gr.setPaddingTop(largepadding);
                gr.setPaddingBottom(20);
                gr.setBorderWidth(0);

                RequisitionServiceCart r = new RequisitionServiceCartDao().getCode(ha);
                bd.addCell(gr);
                gr = new PdfPCell(new Paragraph("REQUISITION  NO: " + r.getRequiServNum(), new Font(Font.FontFamily.HELVETICA,10)));
                gr.setPaddingTop(largepadding);
//gr.setPaddingLeft(smallpadding);
                gr.setBorderWidth(0);
                gr.setColspan(2);

                bd.addCell(gr);

                gr = new PdfPCell(new Paragraph("DEPARTMENT: " + r.getEmployee().getDepartment().getDeptName(), new Font(Font.FontFamily.HELVETICA,10)));
//gr.setPaddingTop(largepadding);
//gr.setPaddingLeft(smallpadding);
                gr.setBorderWidth(0);
                gr.setPaddingBottom(10);
                gr.setColspan(3);
//gr.setBorderWidth(mediumborder);
                bd.addCell(gr);
                gr = new PdfPCell(new Paragraph("Date:" + r.getRequisitionDate(), new Font(Font.FontFamily.HELVETICA,10)));
                gr.setPaddingTop(largepadding);
//gr.setPaddingLeft(smallpadding);
                gr.setBorderWidthBottom(largeborder);

                gr.setPaddingBottom(20);
                gr.setColspan(3);
                gr.setBorderWidth(0);
                bd.addCell(gr);

                doc.add(bd);

                PdfPTable payer = new PdfPTable(6);
                payer.setWidths(new float[]{5f, 20f, 20f, 20f, 20f, 20f});
                payer.setWidthPercentage(tablewidth);
                PdfPCell celp = new PdfPCell();
                celp = new PdfPCell(new Paragraph("S/N", new Font(Font.FontFamily.HELVETICA,8)));
                celp.setPaddingLeft(10);
//celp.setPaddingTop(largepadding);
                celp.setBorderWidthLeft(largeborder);
//celp.setBorderWidthTop(smallborder);
                celp.setBorderWidth(mediumborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Item SP", new Font(Font.FontFamily.HELVETICA,8)));
                celp.setBorderWidthTop(smallborder);
//celp.setPaddingTop(largepadding);
//celp.setBorderWidthRight(largeborder);
                celp.setBorderWidth(mediumborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Quantity ", new Font(Font.FontFamily.HELVETICA,8)));
                celp.setPaddingLeft(10);
                celp.setBorderWidthTop(smallborder);
                celp.setBorderWidth(mediumborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Unit Price", new Font(Font.FontFamily.HELVETICA,8)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Total", new Font(Font.FontFamily.HELVETICA,8)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Supplier Name", new Font(Font.FontFamily.HELVETICA,8)));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);
                for (RequisitionServiceCartList rlist : allreque) {

                    //   for(int i=1;i<10;i++){
                    celp = new PdfPCell(new Paragraph(i + " ", SMALL_BOLD));
                    celp.setPaddingLeft(10);
                    celp.setBorderWidthLeft(largeborder);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);
                    celp = new PdfPCell(new Paragraph("" + rlist.getServicereName(), SMALL_NORMAL));

                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph(" " + rlist.getQuantity(), SMALL_BOLD));
                    celp.setPaddingLeft(10);
//celp.setBorderWidthLeft(largeborder);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setPaddingBottom(10);
//celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);
                    celp = new PdfPCell(new Paragraph("" + rlist.getUnitPrice(), SMALL_NORMAL));
//celp.setBorderWidthTop(smallborder);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);
                    celp = new PdfPCell(new Paragraph("" + rlist.getTotalPrice(), SMALL_NORMAL));
//celp.setBorderWidthTop(smallborder);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);
                    celp = new PdfPCell(new Paragraph("" + rlist.getSupplierName(), SMALL_NORMAL));
//celp.setBorderWidthTop(smallborder);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    i++;
                }

                celp = new PdfPCell(new Paragraph("Received by: ." + r.getEmployee().getFname() + " " + r.getEmployee().getLname(), new Font(Font.FontFamily.HELVETICA,10)));
                celp.setPaddingTop(largepadding);
                celp.setFixedHeight(50);
//celp.setPaddingLeft(10);
                celp.setColspan(3);
                celp.setBorderWidth(smallborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Approved by: ." + r.getLogisticApprovalName(), new Font(Font.FontFamily.HELVETICA,10)));
                celp.setPaddingTop(largepadding);
                celp.setFixedHeight(50);
//celp.setPaddingLeft(10);
                celp.setColspan(3);
                celp.setBorderWidth(smallborder);
                payer.addCell(celp);
                doc.add(payer);
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(r.getRequiServNum() + " downloaded"));
                doc.close();
            } catch (Exception e) {

            }

        } catch (Exception ex) {
        }

    }

    public void generateApprovedGoodRequisition(String requiNumber) {

        Document doc = new Document(new Rectangle(600, 800));
        try {

            try {
                final int smallborder = 0, mediumborder = 1, largeborder = 2;
                final int tablewidth = 105, largepadding = 10, smallpadding = 5;

                Font XLARGE_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 12, BaseColor.BLACK);
                Font LARGE_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 11, BaseColor.BLACK);
                Font LARGE_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 11, BaseColor.BLACK);
                Font MEDIUM_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 10, BaseColor.BLACK);
                Font MEDIUM_BOLD_UNDERLINE = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 10, com.itextpdf.text.Font.UNDERLINE, BaseColor.BLACK);
                Font MEDIUM_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 10, BaseColor.BLACK);
                Font SMALL_BOLD = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_BOLD, 8, BaseColor.BLACK);
                Font SMALL_NORMAL = com.itextpdf.text.FontFactory.getFont(com.itextpdf.text.FontFactory.TIMES_ROMAN, 8, BaseColor.BLACK);
                PdfWriter writer = PdfWriter.getInstance(doc, new FileOutputStream("E:/goodrequisition.pdf"));
                doc.open();
                Image image = Image.getInstance("C:\\Users\\ElitBook\\Desktop\\Online Requisition System For Goods and Services\\web\\MHCImages\\mhcEn2.png");
                image.scaleAbsolute(560, 200);
                PdfPTable head = new PdfPTable(1);
                head.setWidths(new float[]{105f});
                head.setWidthPercentage(105);

                //head.writeSelectedRows(0, -1, 10, head.getTotalHeight() + 590, writer.getDirectContent());
                PdfPCell celo = new PdfPCell();
                celo.addElement(image);
                celo.setUseVariableBorders(true);
                celo.setBorderWidth(0);

                celo.setPadding(0);

                celo.setBorderWidthRight(smallborder);
                head.addCell(celo);

                doc.add(head);
                List<GoodList> allreque = new GoodListDao().getAllGoodListInfoBasedRequeCode(requiNumber);
                int i = 1;
                PdfPTable bd = new PdfPTable(3);
                bd.setWidths(new float[]{50f, 65f, 30f});
                bd.setWidthPercentage(tablewidth);
                PdfPCell gr = new PdfPCell();
//              gr = new PdfPCell(new Paragraph("Promoting freedom, responsibility and professionalism of media ",SMALL_BOLD));
//gr.setPaddingTop(largepadding);
//gr.setPaddingBottom(5);
////gr.setPaddingLeft(smallpadding);
//gr.setBorderWidth(0);
//gr.setBorderWidthBottom(largeborder);
//gr.setColspan(2);
//     bd.addCell(gr);
//      gr = new PdfPCell(new Paragraph(" ",SMALL_BOLD));
//gr.setPaddingTop(largepadding);
//gr.setPaddingBottom(10);
//gr.setPaddingLeft(smallpadding);
//gr.setBorderWidth(0);
//     bd.addCell(gr);

                gr = new PdfPCell(new Paragraph(" ", SMALL_BOLD));
                gr.setPaddingTop(largepadding);
                gr.setPaddingBottom(20);
                gr.setBorderWidth(0);

                RequisitionCart r = new RequisitionCartDao().geRequiCartCode(requiNumber);
                bd.addCell(gr);
                gr = new PdfPCell(new Paragraph("GOOD REQUISITION NO: " + r.getRequisitionNum(), SMALL_BOLD));
                gr.setPaddingTop(largepadding);
//gr.setPaddingLeft(smallpadding);
                gr.setBorderWidth(0);
                gr.setColspan(2);

                bd.addCell(gr);

                gr = new PdfPCell(new Paragraph("DEPARTMENT: " + r.getEmployee().getDepartment().getDeptName(), SMALL_BOLD));
//gr.setPaddingTop(largepadding);
//gr.setPaddingLeft(smallpadding);
                gr.setBorderWidth(0);
                gr.setPaddingBottom(10);
                gr.setColspan(3);
//gr.setBorderWidth(mediumborder);
                bd.addCell(gr);
                gr = new PdfPCell(new Paragraph("Date:" + r.getRequisitionDate(), SMALL_BOLD));
                gr.setPaddingTop(largepadding);
//gr.setPaddingLeft(smallpadding);
                gr.setBorderWidthBottom(largeborder);

                gr.setPaddingBottom(20);
                gr.setColspan(3);
                gr.setBorderWidth(0);
                bd.addCell(gr);

                doc.add(bd);

                PdfPTable payer = new PdfPTable(6);
                payer.setWidths(new float[]{5f, 20f, 20f, 20f, 20f, 20f});
                payer.setWidthPercentage(tablewidth);
                PdfPCell celp = new PdfPCell();
                celp = new PdfPCell(new Paragraph("S/N", SMALL_BOLD));
                celp.setPaddingLeft(10);
//celp.setPaddingTop(largepadding);
                celp.setBorderWidthLeft(largeborder);
//celp.setBorderWidthTop(smallborder);
                celp.setBorderWidth(mediumborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Item", SMALL_NORMAL));
                celp.setBorderWidthTop(smallborder);//celp.setPaddingTop(largepadding);
//celp.setBorderWidthRight(largeborder);
                celp.setBorderWidth(mediumborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Quantity ", SMALL_BOLD));
                celp.setPaddingLeft(10);
                celp.setBorderWidthTop(smallborder);
                celp.setBorderWidth(mediumborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Unit Price", SMALL_NORMAL));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Total", SMALL_NORMAL));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);
                celp = new PdfPCell(new Paragraph("Supplier Name", SMALL_NORMAL));
                celp.setBorderWidth(mediumborder);
                celp.setBorderWidthRight(largeborder);
                payer.addCell(celp);
                for (GoodList rlist : allreque) {

                    //   for(int i=1;i<10;i++){
                    celp = new PdfPCell(new Paragraph(i + " ", SMALL_BOLD));
                    celp.setPaddingLeft(10);
                    celp.setBorderWidthLeft(largeborder);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);
                    celp = new PdfPCell(new Paragraph("" + rlist.getGood().getGoodName(), SMALL_NORMAL));

                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);

                    celp = new PdfPCell(new Paragraph(" " + rlist.getQuantity(), SMALL_BOLD));
                    celp.setPaddingLeft(10);
//celp.setBorderWidthLeft(largeborder);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setPaddingBottom(10);
//celp.setBorderWidthBottom(mediumborder);
                    payer.addCell(celp);
                    celp = new PdfPCell(new Paragraph("" + rlist.getUnitPrice(), SMALL_NORMAL));
//celp.setBorderWidthTop(smallborder);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);
                    celp = new PdfPCell(new Paragraph("" + rlist.getTotalPrice(), SMALL_NORMAL));
//celp.setBorderWidthTop(smallborder);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);
                    celp = new PdfPCell(new Paragraph("" + rlist.getSupplierName(), SMALL_NORMAL));
//celp.setBorderWidthTop(smallborder);
                    celp.setBorderWidth(mediumborder);
                    celp.setBorderWidthBottom(mediumborder);
                    celp.setBorderWidthRight(largeborder);
                    celp.setPaddingBottom(10);
                    payer.addCell(celp);

                    i++;
                }

                celp = new PdfPCell(new Paragraph("Prepared by: ." + r.getEmployee().getFname() + " " + r.getEmployee().getLname(), SMALL_BOLD));
                celp.setPaddingTop(largepadding);
                celp.setFixedHeight(50);
//celp.setPaddingLeft(10);
                celp.setColspan(3);
                celp.setBorderWidth(smallborder);
                payer.addCell(celp);

                celp = new PdfPCell(new Paragraph("Approved by: ." + r.getSeoApprovalName(), SMALL_BOLD));
                celp.setPaddingTop(largepadding);
                celp.setFixedHeight(50);
//celp.setPaddingLeft(10);
                celp.setColspan(3);
                celp.setBorderWidth(smallborder);
                payer.addCell(celp);
                doc.add(payer);
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(r.getRequisitionNum() + " downloaded"));
                doc.close();
            } catch (Exception e) {

            }

        } catch (Exception ex) {
        }

    }

    public String displayDepartmentName(String us) {
        Employee em = ed.retrieveUsername(logedInusername);
        if (!em.getDepartment().getDeptCode().isEmpty()) {
            deptNameDisplay = em.getDepartment().getDeptName();
            return deptNameDisplay;
        }
        return deptNameDisplay;
    }

}
