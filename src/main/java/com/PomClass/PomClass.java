package com.PomClass;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.BaseClass.BaseClass;

public class PomClass extends BaseClass {
	public PomClass(WebDriver driver) {
		PomClass.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	
	//=========================================Login=========================================
	
	@FindBy(name ="email")
	public WebElement emailfield;
	
	@FindBy(name ="password")
	public WebElement passwordfield;
	
	@FindBy(name = "password")
	public WebElement password2;
	
	@FindBy(xpath = "//button[text()='Sign In to Clinic Console']")
	public WebElement submitbtn;
	
	@FindBy(xpath = "(//*[text()='CareIQ'])[3]")
	public WebElement dashboard;
	
	@FindBy(xpath = "//*[@class='hidden text-left leading-tight lg:block']")
	public WebElement profiledropdown;
	
	@FindBy(xpath = "//*[text()='Sign Out']")
	public WebElement signoutbtn;
	
	
	//=========================================Forgot Password=========================================
	
	@FindBy(xpath = "//*[text()='Forgot Password?']")
	public WebElement forgotbtn;
	
	@FindBy(xpath = "//*[@type='email']")
	public WebElement forgotemail;
	
	@FindBy(xpath = "(//*[@type='radio'])[2]")
	public WebElement radiobtn;
	
	@FindBy(xpath = "//*[@type='submit']")
	public WebElement sendpaswdbtn;
	
	@FindBy(xpath = "//*[contains(@type,'text')]")
	public WebElement otpfield;
	
	@FindBy(xpath = "//*[@type='submit']")
	public WebElement otpsendbtn;
	
	@FindBy(name = "newPassword")
	public WebElement newpaswd;
	
	@FindBy(name = "confirmPassword")
	public WebElement confirmpaswd;
	
	@FindBy(xpath = "//*[@type='submit']")
	public WebElement updatebtn;
	
	@FindBy(xpath = "//*[text()='Sign in to your account']")
	public WebElement backtologin;
	
	//=========================================Clinic Profile=========================================
	
	@FindBy(xpath = "//*[text()='Dashboard']")
	public WebElement dashboardpage;
	
	@FindBy(xpath = "//*[text()='Clinic Configuration']")
	public WebElement clinicbtn;
	
	@FindBy(name = "facilityName")
	public WebElement facilityname;
	
	@FindBy(name = "npi")
	public WebElement npifield;
	
	@FindBy(name = "taxonomy")
	public WebElement taxonomy;
	
	@FindBy(xpath = "(//*[@class='react-select__placeholder css-1tj4t3d-placeholder'])[1]")
	public WebElement facilitydropdown;
	
	@FindBy(xpath = "//*[text()='Multi-Specialty Private Practice']")
	public WebElement dropdown;
	
	//=========================================Geography=========================================
	
	@FindBy(xpath = "//*[text()='Operating Geography & Clinic Hours']")
	public WebElement title;
	
	@FindBy(name = "street")
	public WebElement address;
	
	@FindBy(name = "city")
	public WebElement city;
	
	@FindBy(name = "state")
	public WebElement state;
	
	@FindBy(name = "zip")
	public WebElement zipcode;
	
	@FindBy(name = "weekdayHours")
	public WebElement weekdays;
	
	@FindBy(name = "telehealth")
	public WebElement checkbox;
	
	@FindBy(name = "medicalDirector")
	public WebElement doctorname;
	
	
	//=========================================Leadership=========================================
	
	@FindBy(xpath = "//*[text()='Primary Clinic Leadership & Compliance Contact']")
	public WebElement leadership;
	
	@FindBy(name = "email")
	public WebElement doctoremail;
	
	@FindBy(name = "phone")
	public WebElement phonenum;
	
	@FindBy(name = "compliance")
	public WebElement compliance;
	
	@FindBy(xpath = "//*[text()='Save draft & finish later']")
	public WebElement savebtn;
	
	@FindBy(xpath = "//*[text()='Draft saved successfully!']")
	public WebElement successmsg;
	
	
	//=========================================Department=========================================
	
	
	@FindBy(xpath = "//*[text()='Departments & Providers']")
	public WebElement department;
	
	@FindBy(xpath = "(//*[text()='Departments & Doctors'])[2]")
	public WebElement deptpage;
	
	@FindBy(xpath = "//*[@placeholder='Add custom department or specialty...']")
	public WebElement departmentname;
	
	@FindBy(xpath = 
	"(//*[@class='mt-3 flex flex-wrap items-center gap-2 text-xs']//following::button[contains(@class,'inline-flex items-center justify-center gap-2 rounded-sm text-xs font-semibold transition-colors disabled:cursor-not-allowed disabled:opacity-55 cursor-pointer border-transparent bg-transparent text-foreground-secondary hover:bg-accent min-h-8 px-2.5 py-1.5 text-[11px] rounded-full')])[1]")
	public WebElement departmentname2;
	
	@FindBy(xpath = "//*[text()='Add another doctor to roster']")
	public WebElement adddoctor;
	
	@FindBy(xpath = "//*[text()='Add Attending Doctor']")
	public WebElement adddoctorpage;
	
	@FindBy(xpath = "//*[@placeholder='e.g. Dr. Arthur Pendelton, MD']")
	public WebElement namefield;
	
	@FindBy(xpath = "//*[@inputmode='numeric']")
	public WebElement npinum;
	
	@FindBy(id = "//*[@id=':r5t:']")
	public WebElement timeAM;
	
	@FindBy(id = "//*[@id=':r5u:']")
	public WebElement timePM;
	
	@FindBy(xpath = "//*[text()='Save to Roster']")
	public WebElement rosterbtn;
	
	@FindBy(xpath = "//*[text()='Cancel']")
	public WebElement cancelbtn;
	
	@FindBy(xpath = "(//*[@class='react-select__placeholder css-1tj4t3d-placeholder'])[2]")
	public WebElement departmentfield;
	
	@FindBy(xpath = "(//*[text()='Mon–Fri  09:00 - 17:00'])[2]")
	public WebElement schedulefield;
	
	@FindBy(xpath = "//*[text()='Continue to Import Data & Consent']")
	public WebElement continuebtn;
	
	@FindBy(xpath = "//*[@id='react-select-11-placeholder']")
	public WebElement departmentdropdown;
	
	//=========================================Import Data=========================================

	@FindBy(xpath = "//*[text()='Import Historical Data & Configure Consent']")
	public WebElement importpage;
	
	@FindBy(xpath = "//*[@aria-label='Toggle SMS Text Reminders']")
	public WebElement smstoggle;
	
	@FindBy(xpath = "//*[@aria-label='Toggle WhatsApp Verified Nudges']")
	public WebElement wptoggle;
	
	@FindBy(xpath = "//*[@aria-label='Toggle Automated IVR Voice Calls']")
	public WebElement voicecalltoggle;
	
	@FindBy(xpath = "//*[@aria-label='Toggle Encrypted Email & Calendar (.ics)']")
	public WebElement emailtoggle;
	
	@FindBy(xpath = "//*[text()='Drag and drop historical export here']")
	public WebElement uploadbtn;
	
	@FindBy(xpath = "//*[text()='Continue to Review & Launch']")
	public WebElement continuetolaunch;
	
	@FindBy(xpath = "//*[@class='mt-2 text-2xl font-extrabold leading-tight text-slate-950 sm:text-3xl']")
	public WebElement reviewpage;
	
	@FindBy(xpath = "//*[@id=':r1j:']")
	public WebElement cliniccheckbox;
	
	@FindBy(xpath = "//*[text()='Confirm & Launch CareIQ Pilot']")
	public WebElement conitnuetolaunchbtn;
	
	//=========================================DOCTOR MODULE=========================================
	
	@FindBy(xpath = "//*[text()='Doctors']")
	public WebElement doctormodule;
	
	@FindBy(xpath = "//*[@class='space-y-1.5']")
	public WebElement doctordetails;
	
	@FindBy(xpath = "//*[@class='text-base font-bold text-gray-900']")
	public WebElement weeklyschedule;
	
	@FindBy(xpath = "//*[@class='w-9 h-5 flex items-center rounded-full p-0.5 cursor-pointer transition-colors bg-teal-800']")
	public WebElement weeklytogglebtn;
	
	@FindBy(xpath = "//*[@class='w-9 h-5 flex items-center rounded-full p-0.5 cursor-pointer transition-colors bg-gray-300']")
	public WebElement leavetoggel;
	
	@FindBy(xpath = "//*[text()='Leave & Blocks']")
	public WebElement leaveBlock;
	
	@FindBy(xpath = "//*[text()='Slot Templates']")
	public WebElement slottemp;
	
	@FindBy(xpath = "//*[text()='Weekly Hours']")
	public WebElement weeklybtn;
	
	@FindBy(xpath = "//*[text()='Save Schedule']")
	public WebElement saveschedulebtn;
	
	@FindBy(xpath = "//*[text()='Schedule successfully saved for San Francisco!']")
	public WebElement schedulesuccesmsg;
	
	@FindBy(xpath = "//*[@class='px-3 py-2 text-xs cursor-pointer flex justify-between items-center hover:bg-teal-50 transition-colors text-gray-700']")
	public WebElement doctordepartment;
	
	@FindBy(xpath = "//*[@class='truncate']")
	public WebElement alldepartmentdropdown;
	
	//=========================================Patient Module=========================================
	
	@FindBy(xpath = "//*[text()='Patients']")
	public WebElement patientbtn;
	
	@FindBy(xpath = "//*[text()='Register New Patient']")
	public WebElement registerbtn;
	
	@FindBy(xpath = "//*[@class='text-2xl font-bold text-slate-900 tracking-tight']")
	public WebElement newpatinepage;
	
	@FindBy(xpath = "//*[@class='w-full bg-slate-50 border border-slate-200 text-slate-700 text-sm px-3 py-2 rounded font-mono']")
	public WebElement mrnnumber;

	@FindBy(xpath = "//*[@placeholder='91-XXXX-XXXX-XXXX']")
	public WebElement nationalhealthID;
	
	@FindBy(xpath = "//*[@name='name']")
	public WebElement leagalname;

	@FindBy(name = "dateOfBirth")
	public WebElement dateofbirth;
	
	@FindBy(xpath = "//*[@name='bloodGroup']")
	public WebElement bloodgroup;
	
	@FindBy(xpath =
			"//*[@class='grid grid-cols-3 gap-2']//following::button[contains(@class,'inline-flex items-center justify-center gap-2 rounded-sm text-xs font-semibold transition-colors disabled:cursor-not-allowed disabled:opacity-55 cursor-pointer bg-destructive text-dark hover:brightness-110 min-h-[34px] px-3 py-2 text-xs h-[38px] text-xs font-medium rounded border transition cursor-pointer flex items-center justify-center gap-1 capitalize bg-white border-slate-300 text-slate-700 hover:bg-slate-50')]")
	public WebElement genderbtn;
	
	@FindBy(xpath = "(//*[text()='male'])[1]")
	public WebElement malebtn;
	
	@FindBy(xpath = "//*[@name='phone']")
	public WebElement primarynum;
	
	@FindBy(xpath = "//*[@name='alternatePhone']")
	public WebElement alternatemobilenum;
	
	@FindBy(xpath = "//*[@name='email']")
	public WebElement emailbox;
	
	@FindBy(xpath = "//*[@name='address']")
	public WebElement addressbox;
	
	@FindBy(xpath = "//*[@name='city']")
	public WebElement citybox;
	
	@FindBy(xpath = "//*[@name='pincode']")
	public WebElement pincodebox;
	
	@FindBy(xpath = "//*[@class='grid grid-cols-4 bg-slate-100 p-1 rounded-lg border border-slate-200/80 py-1.4']")
	public WebElement languages;
	
	@FindBy(xpath = "//*[text()='Tamil']")
	public WebElement tamillanguage;
	
	@FindBy(xpath = "//*[text()='Explicit opt-in recorded now']//following::button[contains(@class,'inline-flex items-center justify-center gap-2 rounded-sm text-xs font-semibold transition-colors disabled:cursor-not-allowed disabled:opacity-55 cursor-pointer border-transparent bg-transparent text-foreground-secondary hover:bg-accent min-h-[34px] px-3 py-2 text-xs relative !inline-flex !items-center !justify-start !w-11 !h-6 !p-0.5 !min-h-0 !gap-0 !rounded-full !border-0 cursor-pointer transition-colors duration-200 ease-in-out !bg-teal-900 hover:!bg-teal-900')]")
	public WebElement patienttogglebtn;
	
	@FindBy(xpath = "//*[text()='Save & Book Appointment']")
	public WebElement patinetsavebtn;
	
	@FindBy(xpath = "//*[contains(text(),'Review')]")
	public WebElement reviewpatientdetails;
	
	@FindBy(xpath = "//*[contains(text(),'Confirm')]")
	public WebElement confirmbookingbtn;
	
	@FindBy(xpath = "//*[@class='text-base font-bold text-rose-700']")
	public WebElement duplicatedetail;
	
	@FindBy(xpath = "//*[@id=':r3b:']")
	public WebElement duplicateradiobtn1;
	
	@FindBy(xpath = "//*[@id=':r3c:']")
	public WebElement duplicateradiobtn2;
	
	@FindBy(xpath = "//*[@class='inline-flex items-center justify-center gap-2 rounded-sm text-xs font-semibold transition-colors disabled:cursor-not-allowed disabled:opacity-55 cursor-pointer bg-destructive text-dark hover:brightness-110 min-h-[34px] px-3 py-2 text-xs inline-flex h-full items-center justify-center gap-1.5 rounded-lg bg-teal-900 px-3 py-2 text-center text-[11px] font-semibold leading-tight text-white shadow-sm hover:bg-teal-800']")
	public WebElement continuetomergebtn;
	
	
	
	//=====================================================Appointment==================================================
	
	@FindBy(xpath = "//*[text()='Grid View']")
	public WebElement gridview;
	
	@FindBy(xpath = "//*[text()='Roster Table']")
	public WebElement rostertable;
	
	@FindBy(xpath = "//*[@class='flex shrink-0 flex-wrap items-center gap-2']//following::button")
	public WebElement headerbtns;
	
	@FindBy(xpath = "//*[@aria-label='Filter by suite']")
	public WebElement allsuitesbtn;
	
	@FindBy(xpath = "//*[@aria-label='Filter by attendance risk']")
	public WebElement attendacerisk;
	
	@FindBy(xpath = "//*[@class='mt-4 flex flex-wrap gap-1.5']//following::div[@class='cursor-pointer rounded-md px-3 py-1.5 text-xs font-semibold transition-colors bg-violet-50 text-slate-700 hover:bg-violet-100']")
	public WebElement suitesbtn;
	
	@FindBy(xpath = "//*[@aria-label='Next month']")
	public WebElement nextmontbtn;
	
	@FindBy(xpath = "//*[text()='10']")
	public WebElement date;
	
	@FindBy(xpath = "//*[@class='font-bold']")
	public WebElement calender;
	
	@FindBy(xpath = "//*[@class='flex items-center gap-2 font-bold']")
	public WebElement attendencerisk;
	
	@FindBy(xpath = "//*[text()='New Appointment']")
	public WebElement newappointment;
	
	@FindBy(xpath = "//*[text()='Book New Appointment']")
	public WebElement bookappoinment;
	
	@FindBy(xpath = "//*[@class='relative mt-3']")
	public WebElement doctorslot;
	
	@FindBy(xpath = "//*[@class='absolute left-0 right-0 top-full z-30 mt-1 max-h-52 overflow-y-auto rounded-lg border border-slate-200 bg-white shadow-lg']")
	public WebElement doctordropdown;
	
	@FindBy(xpath = "//*[@placeholder='Search patient by name or MRN']")
	public WebElement searchfield;
	
	@FindBy(xpath = "//*[text()='Domnic Toreto']")
	public WebElement patientselection;
	
	@FindBy(xpath = "//*[text()='Confirm & Book Appointment']")
	public WebElement confirmbookbtn;
	
	@FindBy(xpath = "//*[text()='4:45 PM – 5:00 PM']")
	public WebElement timeslot;
	
	@FindBy(xpath = "//*[@class='w-full rounded-lg border border-slate-200 bg-white px-3 py-2.5 text-[12px] text-slate-800 focus:outline-none focus:ring-1 focus:ring-emerald-700 disabled:bg-slate-100']")
	public WebElement timeslotbtn;
	
	@FindBy(xpath = "//*[@class='grid grid-cols-2 gap-1.5 rounded-lg border border-gray-200 bg-[#f3f2f8] p-2']")
	public WebElement encounterbtn;
	
	@FindBy(xpath = "//*[@value='web']")
	public WebElement sourceoption;
	
	@FindBy(xpath = "//*[@name='bookingChannel']")
	public WebElement sourcebtn;
	
	@FindBy(xpath = "//*[@class='grid grid-cols-2 gap-1 text-slate-800']")
	public WebElement categorybtn;

	@FindBy(xpath = "//*[@class='grid grid-cols-3 gap-1.5 text-slate-800']")
	public WebElement bookingchanels;
	
	@FindBy(xpath = "//*[@placeholder='Search patient by name or MRN']")
	public WebElement patientsearchbox;
	
	@FindBy(xpath = "(//*[@class='inline-flex items-center justify-center gap-2 rounded-sm text-xs font-semibold transition-colors disabled:cursor-not-allowed disabled:opacity-55 cursor-pointer border-transparent bg-transparent text-foreground-secondary hover:bg-accent min-h-[34px] px-3 py-2 text-xs w-full !justify-start !rounded-none !text-left !text-xs !text-slate-800'])[5]")
	public WebElement patientname;
	
	//=====================================================Settings==================================================
	
	@FindBy(xpath = "//*[@class='flex items-center relative rounded-lg text-slate-700 hover:bg-slate-100']")
	public WebElement settingsbtn;
	
	@FindBy(xpath = "//*[@class='text-[30px] font-bold leading-[34px] tracking-[-0.7px] text-[#1A1B20]']")
	public WebElement auditpage;
	
	@FindBy(xpath = "//*[@class='min-w-[1191.31px]']")
	public WebElement auditdetails;
	
	@FindBy(xpath = "//*[text()='Users & Roles']")
	public WebElement userbtn;
	
	@FindBy(xpath = "//*[@class='text-xl font-bold text-slate-900']")
	public WebElement userpage;
	
	@FindBy(xpath = "//*[@class='flex flex-wrap items-center gap-2.5']")
	public WebElement filterbtns;
	
	@FindBy(xpath = "//*[text()='Roles & Permissions']")
	public WebElement rolesbtn;
	
	@FindBy(xpath = "//*[@class='grid grid-cols-1 gap-4 sm:grid-cols-2 lg:grid-cols-4']")
	public WebElement tilecards;
	
	@FindBy(xpath = "//*[@class='flex-1 max-w-md rounded-lg border border-slate-300 bg-white']")
	public WebElement usersearch;
	
	
	
	
	
}
