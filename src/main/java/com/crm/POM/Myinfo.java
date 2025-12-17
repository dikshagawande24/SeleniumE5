package com.crm.POM;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Myinfo {
	

	
		@FindBy(xpath = "//span[text()='Admin']")
		private WebElement admin;

		@FindBy(xpath = "//span[text()='PIM']")
		private WebElement pim;

		@FindBy(xpath = "//span[text()='Leave']")
		private WebElement leave;

		@FindBy(xpath = "//span[text()='My Info']")
		private WebElement myInfo;
		
		@FindBy(xpath = "//span[text()='Time']")
		private WebElement time;
		
		@FindBy(xpath = "//span[text()='Recruitment']")
		private WebElement recruitment;
		
		@FindBy(xpath = "//span[text()='Performance']")
		private WebElement performance;
		
		@FindBy(xpath = "//span[text()='Directory']")
		private WebElement directory;
		
	    @FindBy(xpath = "//span[text()='Maintenance']")
	    private WebElement maintenance;
		
		@FindBy(xpath = "//span[text()='Claim']")
		private WebElement claim;
		
		@FindBy(xpath = "//span[text()='Buzz']")
		private WebElement buzz;
		
		@FindBy(xpath="//button[@class=\"oxd-glass-button orangehrm-upgrade-button\"]")
		private WebElement upgrade;

		@FindBy(css = "img[alt='profile picture']")
		private WebElement profileIcon;
		
		@FindBy(xpath = "//a[text()='About']")
		private WebElement aboutBtn;
		
		@FindBy(xpath = "//a[text()='Support']")
		private WebElement SupportBtn;
		
		@FindBy(xpath = "//a[text()='Change Password']")
		private WebElement ChangePasswordBtn;
		
		@FindBy(xpath = "//a[text()='Logout']")
		private WebElement LogoutBtn;
		
		@FindBy(xpath="//img[@class=\"employee-image\"]")
		private WebElement image;
		
		@FindBy(xpath="//a[text()='Personal Details']")
		private WebElement personalDetails;
		
		@FindBy(xpath="//a[text()='Contact Details']")
		private WebElement ContactDetails;
		
		@FindBy(xpath="//a[text()='Emergency Contacts']")
		private WebElement EmergencyContacts;
		
		@FindBy(xpath="//a[text()='Dependents']")
		private WebElement Dependents;
		
		@FindBy(xpath="//a[text()='Immigration']")
		private WebElement Immigration;
		
		@FindBy(xpath="//a[text()='Job']")
		private WebElement Job;
		
		@FindBy(xpath="//a[text()='Salary']")
		private WebElement Salary;
		
		@FindBy(xpath="//a[text()='Report-to']")
		private WebElement Reporto;
		
		@FindBy(xpath="//a[text()='Qualifications']")
		private WebElement Qualifications;
		
		@FindBy(xpath="//a[text()='Memberships']")
		private WebElement Memberships;
		
		@FindBy(xpath = "//label[text()='From Date']/following::input[1]")
		private WebElement from_date;

		@FindBy(xpath = "//label[text()='To Date']/following::input[1]")
		private WebElement to_date;

		@FindBy(xpath = "//div[@class='oxd-select-text oxd-select-text--active']")
		private WebElement status_dropdown;

		@FindBy(xpath = "(//div[@class='oxd-select-text oxd-select-text--active'])[2]")
		private WebElement leaveType_dropdown;

		@FindBy(xpath = "//label[text()='Employee Name']/following::input[1]")
		private WebElement employeeName;

		@FindBy(xpath = "(//div[@class='oxd-select-text oxd-select-text--active'])[3]")
		private WebElement subUnit_dropdown;

		@FindBy(xpath = "//span[@class='oxd-switch-input oxd-switch-input--active --label-right']")
		private WebElement includePast_toggle;
		
		@FindBy(xpath = "//button[text()=' Reset ']")
		private WebElement reset_button;
		
		@FindBy(xpath = "//button[@type='submit']")
		private WebElement search_button;
		
		@FindBy(xpath = "//div[@class='oxd-table-header']//input[@type='checkbox']")
		private WebElement table_header_checkbox;
		
		@FindBy(xpath = "//div[@class='oxd-table-header']")
		private WebElement table_header;

		@FindBy(xpath = "//div[@class='oxd-table-body']")
		private WebElement table_body;
		
		@FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--label-success oxd-table-cell-action-space']")
		private WebElement approve_button;

		@FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--label-danger oxd-table-cell-action-space']")
		private WebElement reject_button;

		@FindBy(xpath = "//i[@class='oxd-icon bi-three-dots-vertical']")
		private WebElement actions_menu;
		
		@FindBy(xpath = "//a[text()='OrangeHRM, Inc']")
		private WebElement footer_text;

		    public My_Info(WebDriver driver) 
		    {
			    PageFactory.initElements(driver, this);
		    }
	      
		    public void clickAdmin() {
				admin.click();
			}

			public void clickPIM() {
				pim.click();
			}

			public void clickLeave() {
				leave.click();
			}

			public void clickMyInfo() {
				myInfo.click();
			}

			public void clickTime() {
				time.click();
			}

			public void clickRecruitment() {
				recruitment.click();
			}

			public void clickPerformance() {
				performance.click();
			}

			public void clickDirectory() {
				directory.click();
			}

			public void clickmaintenance() {
				maintenance.click();
			}

			public void clickclaim() {
				claim.click();
			}
			
			public void clickBuzz() {
				buzz.click();
			}
			
			public void upgrade()
			{
				upgrade.click();
			}
			
			public void Aboutpage()
			{
				aboutBtn.click();
			}
			
			public void SupportBtn()
			{
				SupportBtn.click();
			}
			
			public void ChangePassword()
			{
				ChangePasswordBtn.click();
			}
			
			public void Logout()
			{
				LogoutBtn.click();
			}
			
			public void clickPersonalDetails() {
			    personalDetails.click();
			}

			public void clickContactDetails() {
				image.click();
			}

			public void clickEmergencyContacts() {
			    EmergencyContacts.click();
			}

			public void clickJob() {
			    Job.click();
			}
			
			public void ContactDetails() {
				ContactDetails.click();
			}
			
			public void Dependents() {
				Dependents.click();
			}
			
			public void Immigration() {
				Immigration.click();
			}
			
			public void Salary() {
				Salary.click();
			}
			
			public void Reporto() {
				Reporto.click();
			}
			
			public void Qualifications() {
				Qualifications.click();
			}
			

			public boolean isProfileImageDisplayed() {
			    return image.isDisplayed();
			}
			
			public void setFrom_date(String date) { 
				from_date.sendKeys(date); 
			}
			
			public void setTo_date(String date) { 
				to_date.sendKeys(date); 
			}
			
			public void getStatus_dropdown() { 
				status_dropdown.click(); 
			}
			
			public void getLeaveType_dropdown() { 
				leaveType_dropdown.click(); 
			}
			
			public void setEmployeeName(String name) { 
				employeeName.sendKeys(name); 
			}
			
			public void getSubUnit_dropdown() { 
				subUnit_dropdown.click(); 
			}
			
			public void getIncludePast_toggle() { 
				includePast_toggle.click(); 
			}


			public void getReset_button() {
			    reset_button.click();
			}
			
			public void getSearch_button() {
			    search_button.click();
			}
			
			public void getTable_header_checkbox() {
			    table_header_checkbox.click();
			}
			
			public void getTable_header() {
			    table_header.isDisplayed();
			}

			public void getTable_body() {
			    table_body.isDisplayed();
			}
			
			public void getApprove_button() { 
				approve_button.click(); 
			}

			public void getReject_button() { 
				reject_button.click(); 

			}

			public void getActions_menu() { 
				actions_menu.click(); 
			}
			
			public String getFooter_text() {
				footer_text.click();
				return footer_text.getText();
			}	

	}


