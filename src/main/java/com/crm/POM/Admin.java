package com.crm.POM;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Admin {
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
	
	
	@FindBy(xpath = "//button[contains(@class,'orangehrm-attendance-card-action')]")
    private WebElement punchButton;

    @FindBy(xpath = "//i[@class=\"oxd-icon bi-stopwatch\"]")
    private WebElement timeAtWorkWidget;
    
    @FindBy(xpath = "//p[text()=\" (2) Timesheets to Approve\"]")
    private WebElement timesheetApprove;

    @FindBy(xpath = "//p[text()=\"(1) Pending Self Review\"]")
    private WebElement pendingSelfReview;

    @FindBy(xpath = "//p[text()=\"(1) Candidate to Interview\"]")
    private WebElement candidateToInterview;
    
    @FindBy(xpath = "//button[@title='Assign Leave']")
    private WebElement assignLeave;

    @FindBy(xpath = "//button[@title='Timesheets']")
    private WebElement leaveList;

    @FindBy(xpath = "//button[@title='Leave List']")
    private WebElement timesheets;

    @FindBy(xpath = "//button[@title='Apply Leave']")
    private WebElement applyLeave;

    @FindBy(xpath = "//button[@title='My Leave']")
    private WebElement myLeave;

    @FindBy(xpath = "//button[@title)='My Timesheet']")
    private WebElement myTimesheet;
    
    @FindBy(xpath = "//p[text()='manda akhil user']")
    private WebElement firstBuzzPost;

    @FindBy(xpath = "//p[text()='Sania  Shaheen']")
    private WebElement buzzScrollArea1;
    
    @FindBy(xpath = "//p[text()='Rebecca  Harmony']")
    private WebElement buzzScrollArea3;
      
    @FindBy(xpath = "//i[@class='oxd-icon bi-gear-fill orangehrm-leave-card-icon']")
    private WebElement EmployeesonLeaveToday;

    @FindBy(xpath = "//span[text()='Human Resources']")
    private WebElement HumanResources;

    @FindBy(xpath = "//span[text()='Administration']")
    private WebElement Administration;

    @FindBy(xpath = "//span[text()='Sales & Marketing']")
    private WebElement SalesMarketing;

    @FindBy(xpath = "//span[text()='Client Services']")
    private WebElement ClientServices;
    
    @FindBy(xpath = "//span[text()=\"Unassigned\"]")
    private WebElement Unassigned;
     
    @FindBy(xpath = "//span[text()='Texas R&D']")
    private WebElement Texas;
    
    @FindBy(xpath = "//span[text()='New York Sales Office]")
    private WebElement Sales;
    
    @FindBy(xpath = "//span[@title='Unassigned']")
    private WebElement Unassigned1;
    
	
	public DashboardPage(WebDriver driver) {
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
	
	 public void clickPunchButton()
	 {
	       punchButton.click();
	 }

	    public void clickTimesheetApprove() {
	        timesheetApprove.click();
	    }

	    public void clickPendingSelfReview() {
	        pendingSelfReview.click();
	    }

	    public void clickCandidateToInterview() {
	        candidateToInterview.click();
	    }

	    public void clickAssignLeave() {
	        assignLeave.click();
	    }

	    public void clickLeaveList() {
	        leaveList.click();
	    }

	    public void clickTimesheets() {
	        timesheets.click();
	    }

	    public void clickApplyLeave() {
	        applyLeave.click();
	    }

	    public void clickMyLeave() {
	        myLeave.click();
	    }

	    public void clickMyTimesheet() {
	        myTimesheet.click();
	    }

	    public void clickFirstBuzzPost() {
	        firstBuzzPost.click();
	    }

	    public void buzzScrollArea1() {
	    	buzzScrollArea1.click();
	    }
	    
	    public void buzzScrollArea3() {
	    	buzzScrollArea3.click();
	    }
	    
	    public void EmployeesonLeaveToday() {
	    	EmployeesonLeaveToday.click();
	    }
	    
	    public void HumanResources() {
	    	HumanResources.click();
	    }
	    
	    
	    public void Administration() {
	    	Administration.click();
	    }
	    
	    public void SalesMarketing() {
	    	SalesMarketing.click();
	    }
	    
	    public void ClientServices() {
	    	ClientServices.click();
	    }
	    
	    public void Unassigned() {
	    	Unassigned.click();
	    }
	    
	    public void Texas() {
	    	Texas.click();
	    }
	    
	    public void Sales() {
	    	Sales.click();
	    }
	    
	    public void Unassigned1() {
	    	Unassigned1.click();
	    }
	    
	    public void logout() {
		profileIcon.click();
	  }
}
