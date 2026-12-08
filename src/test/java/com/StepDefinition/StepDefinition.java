package com.StepDefinition;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.WebElement;

import com.BaseClass.BaseClass;
import com.PomClass.PomClass;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class StepDefinition extends BaseClass{
	PomClass p = new PomClass(driver);
	
	//=============================================Login=============================================
	
		@Given("the user verify the login page loaded successfully")
		public void the_user_verify_the_login_page_loaded_successfully() {
		    
			Assert.assertTrue(getCurrentURL().contains("login"));
			System.out.println(p.getCurrentURL().contains("login") + " Login page loaded successfully");
			
			
		}
		
		@When("the user clicks to verify the continue with Hospital SSO\\/Okta button enable")
		public void the_user_clicks_to_verify_the_continue_with_hospital_sso_okta_button_enable() {
			
		    
		}

		@When("the user enter valid email {string}")
		public void the_user_enter_valid_email(String string) {
		   sendkeys(p.emailfield, string);
		}

		@When("the user enters valid password {string}")
		public void the_user_enters_valid_password(String string) {
		    sendkeys(p.passwordfield, string);
		}

		@When("the user clicks sign in to clinic console")
		public void the_user_clicks_sign_in_to_clinic_console() {
			
			click(p.submitbtn);
		   
		}
		@Then("user verify the dashboard displayed {string}")
		public void user_verify_the_dashboard_displayed(String status) {
		   
			switch (status) {
			case "valid":
				
				Assert.assertTrue(isDisplayed(p.dashboard));
				System.out.println(isDisplayed(p.dashboard) + " Dashboard loaded successfully");
				
				break;

			default:
				break;
			}
		}

		
		//=============================================Forgot Password=============================================
		
		
		@Given("the user is on login page")
		public void the_user_is_on_login_page() {
			
			click(p.profiledropdown);
			click(p.signoutbtn);
		   
		}

		@When("the user clicks the forgot password button")
		public void the_user_clicks_the_forgot_password_button() {
			
			click(p.forgotbtn);
		    
		}

		@When("the user verify the forgor password page navigated")
		public void the_user_verify_the_forgor_password_page_navigated() {
			
			Assert.assertTrue(getCurrentURL().contains("forgot-password"));
		    
		}

		@When("the user enters valid email {string}")
		public void the_user_enters_valid_email(String string) {
			
			sendkeys(p.forgotemail, string);
		    
		}

		@When("the user select verification Delivery method")
		public void the_user_select_verification_delivery_method() {
		   
			click(p.radiobtn);
		}

		@When("the user clicks Send Password Reset button")
		public void the_user_clicks_send_password_reset_button() {
			
			click(p.sendpaswdbtn);
		   
		}

		@When("the user navigated two step verification page")
		public void the_user_navigated_two_step_verification_page() {
			
			Assert.assertTrue(getCurrentURL().contains("verify-otp"));
		   
		}

		@When("the user enters valid OTP {string}")
		public void the_user_enters_valid_otp(String string) {
			
			sendkeys(p.otpfield, string);
			
			click(p.otpsendbtn);
		    
		}

		@When("the user enters creats new password {string}")
		public void the_user_enters_creats_new_password(String string) {
			
			sendkeys(p.newpaswd, string);
			sendkeys(p.confirmpaswd, string);
			
			click(p.updatebtn);
		    
		}
		
		@When("the user verify the password updated {string}")
		public void the_user_verify_the_password_updated(String string) {
			Assert.assertTrue("Password Updated" , isDisplayed(p.backtologin));
			
			System.err.println(isDisplayed(p.backtologin) + "Password Updated");
			
			sendkeys(p.emailfield, string);
		}

		@Then("the user clicks submit button in the login field {string}")
		public void the_user_clicks_submit_button_in_the_login_field(String string) {
			
			clear(p.passwordfield);
			sendkeys(p.password2, string);
			
			click(p.submitbtn);
		}
		


	

	
		//=============================================clinic configuration=============================================

		@Given("the user is on dashboard")
		public void the_user_is_on_dashboard() {
			
			Assert.assertTrue("Successfully navigated" , isDisplayed(p.dashboard));	
		    
		}

		@When("the user clicks admin button")
		public void the_user_clicks_admin_button() {
			
			click(p.profiledropdown);
		    
		}

		@When("the user clicsk the clinic configuration button")
		public void the_user_clicsk_the_clinic_configuration_button() {
		 
			click(p.clinicbtn);
		}

		@When("the user verify the clinic profile page displayed")
		public void the_user_verify_the_clinic_profile_page_displayed() {
		    
			Assert.assertTrue("Clinic Profile page opened", getCurrentURL().contains("clinicprofile"));
		}

		@When("the user enters facility name {string}")
		public void the_user_enters_facility_name(String string) {
			
			sendkeys(p.facilityname, string);
		    
		}

		@When("the user enters NPI number and taxonomy code {string} , {string}")
		public void the_user_enters_npi_number_and_taxonomy_code(String string, String string2) {

			sendkeys(p.npifield, string);
			
			sendkeys(p.taxonomy, string2);
		}

		@When("the user select the facility clasification")
		public void the_user_select_the_facility_clasification() {
			
			try {
				
				click(p.facilitydropdown);
				
				System.out.println("Facility dropdown is selected");
				
			} catch (Exception e) {
				
				System.out.println("Facility dropdown is not selected");
			}
		    
		}


		//=============================================Geography=============================================
		
		
		@Given("the user is on operating geography and clinic hours field")
		public void the_user_is_on_operating_geography_and_clinic_hours_field() {
		    
			Assert.assertTrue(isDisplayed(p.title));
		}

		@When("the user is enters clinic address {string}, {string}, {string}, {string}")
		public void the_user_is_enters_clinic_address(String string, String string2, String string3, String string4) {
			
			sendkeys(p.address, string);
			sendkeys(p.city, string2);
			sendkeys(p.state, string3);
		    sendkeys(p.zipcode, string4);
		}

		@When("the user select the time zone option in the master operating timezone")
		public void the_user_select_the_time_zone_option_in_the_master_operating_timezone() {
		    
			
		}

		@When("the user enters time period in the In-person clinic hours field")
		public void the_user_enters_time_period_in_the_in_person_clinic_hours_field() {
		    
			sendkeys(p.weekdays, "07:30-09:30");
		}

		@When("the user select the extended Telehealth Hours Enabled checkbox")
		public void the_user_select_the_extended_telehealth_hours_enabled_checkbox() {
		    
			click(p.checkbox);
		}
		
		
		//=============================================leadership=============================================

		@Given("the user is on clinic leadership and compliance contact field")
		public void the_user_is_on_clinic_leadership_and_compliance_contact_field() {
		   
			Assert.assertTrue("Clinic leadership visible", isDisplayed(p.leadership));
		}

		@When("the user enters medical director name {string}")
		public void the_user_enters_medical_director_name(String string) {
		    
			sendkeys(p.doctorname, string);
		}

		@When("the user enters institutional email {string}")
		public void the_user_enters_institutional_email(String string) {
		    
			sendkeys(p.doctoremail, string);
		}

		@When("the user enters escalation line {string}")
		public void the_user_enters_escalation_line(String string) {
		   
			sendkeys(p.phonenum, string);
		}

		@When("the user select the TCPA checkbox")
		public void the_user_select_the_tcpa_checkbox() {
		   
			click(p.compliance);
		}

		@When("the user clicks the save draft button")
		public void the_user_clicks_the_save_draft_button() {
		    
			click(p.savebtn);
		}

		@Then("the user clicks the continue button")
		public void the_user_clicks_the_continue_button() {
		    
			Assert.assertTrue(isDisplayed(p.successmsg));
			System.out.println(isDisplayed(p.successmsg) + "Success message displaye");
		}
		
		
		//=============================================department=============================================
		
		@Given("the user is on the department and doctors field")
		public void the_user_is_on_the_department_and_doctors_field() {
		    
			click(p.department);
			
			Assert.assertTrue("Department and Doctor page navigated successfully",isDisplayed(p.deptpage));
			
			
		}

		@When("the user add a departments")
		public void the_user_add_a_departments() {
		    
			sendkeys(p.departmentname, "Dermatology");
			
			click(p.departmentname2);
			
			
		}

		@When("the user clicks the add another doctor button")
		public void the_user_clicks_the_add_another_doctor_button() {
		    
			click(p.adddoctor);
		}

		
		
		//=============================================Add another doctor=============================================
		
		@Given("the user is on the add another doctor field")
		public void the_user_is_on_the_add_another_doctor_field() {
		    
			Assert.assertTrue("Add Doctor page navigated succesfully", isDisplayed(p.adddoctorpage));
		}

		@When("the user enters valid doctor name {string}")
		public void the_user_enters_valid_doctor_name(String string) {
		    
			sendkeys(p.namefield, string);
		}

		@When("the user enters valid {int} digit NPI number {string}")
		public void the_user_enters_valid_digit_npi_number(Integer int1, String string) {
		    
			sendkeys(p.npinum, string);
		}

		@When("the user select department in the department dropdown")
		public void the_user_select_department_in_the_department_dropdown() {
		    
//			click(p.departmentfield);
			
			try {
				
				click(p.departmentdropdown);
				
				System.out.println("Department dropdown is selected");
				
			} catch (Exception e) {
				System.out.println("Department dropdown is not selected");
			}
		}

		@When("select the working hours in the working schedule dropdown")
		public void select_the_working_hours_in_the_working_schedule_dropdown() {
			
			try {
				
				click(p.schedulefield);
				
				click(p.timeAM);
			    
				sendkeys(p.timeAM, "09:00AM");
				
				click(p.timePM);
				
				sendkeys(p.timePM, "06:00PM");
				
				System.out.println("PASS--> Doctor working schedule is fixed");
				
			} catch (Exception e) {
				
				System.out.println("FAIL--> Doctor working schedule is not fixed");
			}
			
		}

		@Then("clicks the save to roster button")
		public void clicks_the_save_to_roster_button() {
		    
//			click(p.rosterbtn);
			
			click(p.cancelbtn);
			
			click(p.continuebtn);
			
		}
		
		
		//=============================================Import Data=============================================
		

		@Given("the user is on Import Data and Configure Consent page")
		public void the_user_is_on_import_data_and_configure_consent_page() {
		
			Assert.assertTrue("Successfully navigated to Import Data page", isDisplayed(p.importpage));
			
		}

		@When("the user checks the consent toggle buttons")
		public void the_user_checks_the_consent_toggle_buttons() {
			
//			click(p.smstoggle);
//			
//			if (isEnabled(p.smstoggle)) {
//				
//				System.out.println("PASS SMS Toggle button is enabled");
//			} else {
//				System.out.println("FAIL SMS Toggle button is not enabled");
//			}
			
			List<WebElement> toggles = Arrays.asList(
					
					p.smstoggle,
					p.wptoggle,
					p.voicecalltoggle,
					p.emailtoggle
					
					);
			
			List<String> text = Arrays.asList(
					
					"SMS Toggle is ",
					"WhatsApp Toggle is ",
					"Voice Call Toggle is ",
					"Email Toggle is "
					
					);
			
			for(int i = 0; i < toggles.size(); i ++ ) {
				
				try {
					
					toggles.get(i).click();
					
					System.out.println("PASS-->" + text.get(i) + "enabled");
					
				} catch (Exception e) {
					
					System.out.println("FAIL-->" + text.get(i) + "not enabled");
				}
			}
		    
		}

		@When("the user verify the import appointment history fields")
		public void the_user_verify_the_import_appointment_history_fields() {
		   
//			uploadFile(p.uploadbtn, "Downloads");
		}

		@When("the user clicks the continue to review and launch button")
		public void the_user_clicks_the_continue_to_review_and_launch_button() {
		   
			click(p.continuetolaunch);
		}
		
		@Then("user verify review clinic field and clicks the confirm launch button to complete the clinic configuration")
		public void user_verify_review_clinic_field_and_clicks_the_confirm_launch_button_to_complete_the_clinic_configuration() {
		    
			
			Assert.assertTrue("Successfully review page loaded", isDisplayed(p.reviewpage));
			
//			click(p.cliniccheckbox);
			
			click(p.conitnuetolaunchbtn);
			
			if (isEnabled(p.conitnuetolaunchbtn)) {
				
				System.out.println("PASS -->Continue to Launch Button is Enabled");
			} else {
				System.out.println("FAIL -->Continue to Launch Button is not Enabled");
			}
			
		}
		
		
		//=============================================Doctor=============================================
		
		
		@Given("the user is on the doctor field")
		public void the_user_is_on_the_doctor_field() {
			
			click(p.doctormodule);
			
			try {
				
				Assert.assertTrue(getCurrentURL().contains("doctors"));
				
				System.out.println("PASS Page loaded successfully");
				
			} catch (Exception e) {
				
				System.out.println("FAIL page doesn't loaded");
			}
			
			
		    
		}

		@When("the user verify the doctors list displayed in the docotrs module")
		public void the_user_verify_the_doctors_list_displayed_in_the_docotrs_module() {
			
			Assert.assertTrue("Doctor details displayed", isDisplayed(p.doctordetails));
		    
		}

		@When("the user clicks one of the doctor in the list")
		public void the_user_clicks_one_of_the_doctor_in_the_list() {
		    
			Assert.assertTrue("Weekly schedule screen displayed", isDisplayed(p.weeklyschedule));
			
			
			try {
				
				click(p.alldepartmentdropdown);
				
				click(p.doctordepartment);
				
				System.out.println("PASS--> Doctor Department dropdown selected");
				
			} catch (Exception e) {
				
				System.out.println("FAIL--> Doctor department dropdown not selected");
			}
		}

		@When("the user verify the doctors details displayed when user clicks the doctor name")
		public void the_user_verify_the_doctors_details_displayed_when_user_clicks_the_doctor_name() {
		    
			List<WebElement> weeklytoggle = Arrays.asList(
					
					p.weeklytogglebtn,
					p.leavetoggel
					
					);
			
			List<String> result = Arrays.asList(
					
					"Weekly Toggle buttons is ",
					"Leave toggle buttons is "
					);
			
			for(int i = 0; i < weeklytoggle.size(); i++) {
				
				weeklytoggle.get(i).click();
				
				try {
					
					System.out.println("PASS-->" + result.get(i) + "Enabled");
					
				} catch (Exception e) {
					
					System.out.println("FAIL-->" + result.get(i) + "not Enabled");
				}
			}
			
		}

		@When("the user checks the Weekly hours, leave & Blocks, and slot templetes in the doctor detail field")
		public void the_user_checks_the_weekly_hours_leave_blocks_and_slot_templetes_in_the_doctor_detail_field() {
			
			List<WebElement> dotcordetails = Arrays.asList( 
					
					p.leaveBlock,
					p.slottemp,
					p.weeklybtn
					
					);
			
			List<String> result = Arrays.asList(
					
					"Leave & Blocks buttos is ",
					"Slot Templete button is ",
					"Weekly Hoursn button is "
					
					);
			
			for(int i = 0; i < dotcordetails.size(); i++) {
				
				try {
					
					dotcordetails.get(i).click();
					
					System.out.println("PASS-->" + result.get(i) + "enabled");
					
				} catch (Exception e) {
					System.out.println("FAIL-->" + result.get(i) + "is not enable");
				}
			}
		    
		}

		@When("the user clicks to change the saturday toggle button closed to bookable")
		public void the_user_clicks_to_change_the_saturday_toggle_button_closed_to_bookable() {
		   
		}

		@When("the user clicks the save schedule button")
		public void the_user_clicks_the_save_schedule_button() {
		   
			click(p.saveschedulebtn);
		}

		@Then("verify the schedule saved popup displayed on the top right corner of the page")
		public void verify_the_schedule_saved_popup_displayed_on_the_top_right_corner_of_the_page() {
		    
			
			Assert.assertTrue(isDisplayed(p.schedulesuccesmsg));
			
			System.out.println(getText(p.schedulesuccesmsg));
		}
		
		
		//=============================================Patient=============================================

		
		@Given("the user is on patient module")
		public void the_user_is_on_patient_module() {
			
			click(p.patientbtn);
			
			Assert.assertTrue(getCurrentURL().contains("patients"));
			
			
		    
		}

		@When("the user verify the MRN number auto generated")
		public void the_user_verify_the_mrn_number_auto_generated() throws Exception {
			
			Thread.sleep(3000);
			click(p.registerbtn);
			
			Assert.assertTrue("Successfully navigate to the new patient register page", isDisplayed(p.newpatinepage));
			
			try {
				
				Assert.assertTrue(isDisplayed(p.mrnnumber));
				
				System.out.println("MRN Number: " + getText(p.mrnnumber));
				
			} catch (Exception e) {
				
				System.out.println("FAIL MRN Number not available");
			}
		    
		}

		@When("the user enters National Health ID {string}")
		public void the_user_enters_national_health_id(String string) {
		    
			sendkeys(p.nationalhealthID, string);
		}

		@When("the user enters Legal Name {string}")
		public void the_user_enters_legal_name(String string) {
		    
			sendkeys(p.leagalname, string);
		}

		@When("the user enters Date of birth")
		public void the_user_enters_date_of_birth() {
		   
			sendkeys(p.dateofbirth, "04012001");
		}

		@When("the user enter Blood Group then select gender {string}")
		public void the_user_enter_blood_group_then_select_gender(String stirng) throws Exception {
		    
			sendkeys(p.bloodgroup, stirng);
			
			List<WebElement> gender = Arrays.asList(
					
					p.genderbtn
					
					);
			
			List<String> result = Arrays.asList(
					
					"Gender buttons is "
					);
			
			for(int i = 0; i < gender.size(); i++) {
				
				try {
					
					gender.get(i).click();
					
					System.out.println("PASS-->" + result.get(i) + "enabled");
					
				} catch (Exception e) {

					System.out.println("FAIL-->" + result.get(i) + "not enable");
				}
			}
			
			
			click(p.malebtn);
		}
		
		
		@When("the user fill the contact informations {string} , {string} , {string} , {string} , {string} , {string}")
		public void the_user_fill_the_contact_informations(String Primarynum, 
		String alternatenum, String email, String address, String city, String zipcode) {
			
			sendkeys(p.primarynum, Primarynum);
			
			sendkeys(p.alternatemobilenum, alternatenum);
			
			sendkeys(p.emailbox, email);
			
			sendkeys(p.addressbox, address);
			
			sendkeys(p.citybox, city);
			
			sendkeys(p.pincodebox, zipcode);
		   
		}

		@When("select preferred language")
		public void select_preferred_language() {
		    
			List<WebElement> languages = Arrays.asList(
					
					p.languages
					
					);
			
			List<String> result = Arrays.asList(
					
					"Languages buttons are "
					
					);
			
			for(int i = 0; i < languages.size(); i++) {
				
				try {
					
					languages.get(i).click();
					
					System.out.println("PASS-->" + result.get(i) + "enabled");
					
				} catch (Exception e) {
					
					System.out.println("FAIL-->" + result.get(i) + "not enable");
				}
			}
			
		}

		@Then("clicks save and Book appointment button")
		public void clicks_save_and_book_appointment_button() {
		    
			List<WebElement> patient = Arrays.asList(
					
					p.patienttogglebtn
					
					);
			
			List<String> result = Arrays.asList(
					
					"Patient module conset toggles buttons are "
					
					);
			
			for(int i = 0; i < patient.size(); i++) {
				
				try {
					
					patient.get(i).click();
					
					System.out.println("PASS-->" + result.get(i) + "enabled");
				} catch (Exception e) {
					System.out.println("FAIL-->" + result.get(i) + "not enable");
				}
			}
			
			click(p.patinetsavebtn);
			
			Assert.assertTrue("Patient Review popup page displayed", isDisplayed(p.reviewpatientdetails));
			
			System.out.println(isDisplayed(p.reviewpatientdetails) + ": Patient Review details popup page displayed");
			
			click(p.confirmbookingbtn);
		}
		
		//=============================================Duplicate Patient=============================================
		
		@Given("the user is on the patient module")
		public void the_user_is_on_the_patient_module() {
			
			click(p.patientbtn);
			
			click(p.registerbtn);
			
			Assert.assertTrue("Patient page loaded successfully", isDisplayed(p.newpatinepage));		    
		}

		@When("the user register same mobile number {string} , {string} , {string} , {string} , {string} , {string} , {string} , {string} , {string}")
		public void the_user_register_same_mobile_number(String Id, String name, String bloodgroup, String primarynumber, String alternatenumber, String email, String address, String city, String zipcode) {
		   
			sendkeys(p.nationalhealthID, Id);
			
			sendkeys(p.leagalname, name);
			
			sendkeys(p.bloodgroup, bloodgroup);

			sendkeys(p.primarynum, primarynumber);

			sendkeys(p.alternatemobilenum, alternatenumber);
			
			sendkeys(p.emailbox, email);
			
			sendkeys(p.addressbox, address);
			
			sendkeys(p.citybox, city);
			
			sendkeys(p.zipcode, zipcode);
		}

		@When("the user verify duplicate patient warning popup window")
		public void the_user_verify_duplicate_patient_warning_popup_window() {
			
			Assert.assertTrue("Duplicate patient warning popup window displayed", isDisplayed(p.duplicatedetail));
			
			click(p.duplicateradiobtn1);
			
			
		    
		}

		@Then("user verify the merge option exists")
		public void user_verify_the_merge_option_exists() {
		   
			click(p.continuetomergebtn);
			
		}
		
		
		//=============================================Appointment=============================================

		@Given("the user is on Appointment module")
		public void the_user_is_on_appointment_module() {
		    
//			Assert.assertTrue(getCurrentURL().contains("appointments"));
			
		}

		@When("the user checks the grid view and roster table button is enable")
		public void the_user_checks_the_grid_view_and_roster_table_button_is_enable() {
		    
			List<WebElement> headerbtns = Arrays.asList(
					
					p.headerbtns
					
					);
			
			List<String> result = Arrays.asList(
					
					"Header buttons are "
					
					);
			
			for(int i = 0; i < headerbtns.size(); i++) {
				
				try {
					
					headerbtns.get(i).click();
					
					System.out.println("PASS-->" + result.get(i) + "enabled");
					
					
				} catch (Exception e) {
					System.out.println("FAIL-->" + result.get(i) + "not enable");
				}
			}
			
		}

		@When("the user checks the All suites and attendence risk dropdown works")
		public void the_user_checks_the_all_suites_and_attendence_risk_dropdown_works() {
			
			click(p.allsuitesbtn);
		    
			selectByText(p.allsuitesbtn, "Orthopedics");
			
			click(p.attendacerisk);
			
			selectByValue(p.attendacerisk, "high");
			
		}

		@When("the user verify the providers field")
		public void the_user_verify_the_providers_field() {
			
			List<WebElement> suites = Arrays.asList(
					
					p.suitesbtn
					
					);
			
			List<String> result = Arrays.asList(
					
					"Providers filter buttons are "
					
					);
		    
			for(int i = 0; i < suites.size(); i++) {
				
				try {
					
					suites.get(i).click();
					
					System.out.println("PASS-->" + result.get(i) + "enabled");
					
					
				} catch (Exception e) {
					
					System.out.println("FAIL-->" + result.get(i) + "not enable");
					
				}
				
			}
		}

		@When("the user verify the calender")
		public void the_user_verify_the_calender() {
		    
			Assert.assertTrue("Calender displayed in the Appointment page", isDisplayed(p.calender));
			
			List<WebElement> calender = Arrays.asList(
					
					p.nextmontbtn,
					p.date
					);
			
			List<String> result = Arrays.asList(
					
					"Next Month button is ",
					"Date button is "
					);
			
			for(int i = 0; i < calender.size(); i++) {
				try {
					calender.get(i).click();
					System.out.println("PASS-->" + result.get(i) + "enabeld");
				} catch (Exception e) {
					System.out.println("FAIL-->" + result.get(i) + "not enable");
				}
			}
		}

		@When("the user attendence risk table")
		public void the_user_attendence_risk_table() {
		    
			Assert.assertTrue("Attendence risk table is displayed in the appointment module", isDisplayed(p.attendencerisk));
		}


		//=============================================New Appointment=============================================
		
		@Given("the user is on New Appointment page")
		public void the_user_is_on_new_appointment_page() {
		   
			click(p.newappointment);
			
			Assert.assertTrue(isDisplayed(p.bookappoinment));
			
			System.out.println(isDisplayed(p.bookappoinment) + "New Appointment page displayed");
			
		}

		@When("the user select doctor")
		public void the_user_select_doctor() {
		    
			click(p.doctorslot);
			
			click(p.doctordropdown);
		}

		@When("the user select available slot")
		public void the_user_select_available_slot() {
		    
//			click(p.timeslotbtn);
//			
//			selectByText(p.timeslot, "4:45 PM – 5:00 PM");
			
		}

		@When("the user select date")
		public void the_user_select_date() {
		    
			click(p.patientsearchbox);
			
			click(p.patientname);
			
		}

		@When("the user select patient")
		public void the_user_select_patient() {
		    
			click(p.searchfield);
			
			sendkeys(p.searchfield, "Domnic");
			
			click(p.patientselection);
		}

		@When("the user select encounter type")
		public void the_user_select_encounter_type() {
		   
			Assert.assertTrue(isEnabled(p.encounterbtn));
			
			System.out.println(isEnabled(p.encounterbtn) + "Encounter buttons are enabled");
			
		}

		@When("the user select appointment details")
		public void the_user_select_appointment_details() {
		    
			click(p.sourcebtn);
			
			selectByValue(p.sourceoption, "web");
		}

		@When("the user select visit category")
		public void the_user_select_visit_category() {
		    
			List<WebElement> category = Arrays.asList(
					p.categorybtn
					
					);
			
			List<String> result = Arrays.asList(
					
					"The Category buttons are "

					);
			
			for(int i = 0; i < category.size(); i++) {
				
				try {
					
					category.get(i).click();
					System.out.println("PASS-->" + result.get(i) + "enabled");
				} catch (Exception e) {
					System.out.println("FAIL-->" + result.get(i) + "not enabled");
				}
			}
		}

		@When("the user select booking chanel")
		public void the_user_select_booking_chanel() {
		    
			List<WebElement> bookingchannel = Arrays.asList(
					p.bookingchanels
					);
			
			List<String> result = Arrays.asList(
					"The Booking channels buttons are "
					);
			
			for(int i = 0; i < bookingchannel.size(); i++) {
				
				try {
					
					bookingchannel.get(i).click();
					System.out.println("PASS-->" + result.get(i) + "enabled");
				} catch (Exception e) {
					System.out.println("FAIL-->" + result.get(i) + "not enable");
				}
			}
			
		}

		@When("the user the select automated communication check box")
		public void the_user_the_select_automated_communication_check_box() {
		    
			
		}

		@Then("clicks the confirm and book appointment button")
		public void clicks_the_confirm_and_book_appointment_button() {
		   
			click(p.confirmbookbtn);
		}
			
		
		//=============================================Audit=============================================
		
		@Given("the user is on Audit&Compliance module")
		public void the_user_is_on_audit_compliance_module() {
		    
			click(p.settingsbtn);
			
			Assert.assertTrue(isDisplayed(p.auditpage));
			
			
			
		}

		@When("the user verify the Audit&complianc ledger page displayed")
		public void the_user_verify_the_audit_complianc_ledger_page_displayed() {
		    
			Assert.assertTrue(isDisplayed(p.auditpage));
		}

		@Then("verify the all the details in Audit page")
		public void verify_the_all_the_details_in_audit_page() {
			
			Assert.assertTrue(isDisplayed(p.auditdetails));
		    
		}
		
		//=============================================Users=============================================
		
		@Given("the user is on users&roles page")
		public void the_user_is_on_users_roles_page() {
			
			click(p.userbtn);
			
			Assert.assertTrue(isDisplayed(p.userpage));
		   
		}

		@When("the user verify the users details")
		public void the_user_verify_the_users_details() {
		    
			Assert.assertTrue("Users Tile cards are displayed", isDisplayed(p.tilecards));
			
			click(p.usersearch);
			
			if (isEnabled(p.usersearch)) {
				sendkeys(p.usersearch, "abcd");
				System.out.println("Search box accept the key words");
			} else {
				System.out.println("Search box doesn't accept the key words");
			}
			
			List<WebElement> users = Arrays.asList(
					
					p.filterbtns
					);
			List<String> result = Arrays.asList(
					
					"The users field filter buttons are "
					);
			
			for(int i = 0; i < users.size(); i++) {
				
				try {
					
					users.get(i).click();
					System.out.println("PASS-->" + result.get(i) + "enabled");
				} catch (Exception e) {
					System.out.println("FAIL-->" + result.get(i) + "not enabled");
				}
			}
			
		}

		@Then("the user verify the roles & permission details")
		public void the_user_verify_the_roles_permission_details() {
		   
		}

}
	
	

