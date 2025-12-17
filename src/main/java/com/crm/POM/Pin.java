package com.crm.POM;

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


@FindBy(xpath = "//input[@placeholder='Type for hints...']")
private WebElement employeeName;

@FindBy(xpath = "//label[text()='Employee Id']/parent::div/following-sibling::div/input")
private WebElement employeeId;

@FindBy(xpath = "//label[text()='Employment Status']/parent::div/following-sibling::div//div[contains(@class,'select-text')]")
private WebElement employmentStatusDropdown;

@FindBy(xpath = "//label[text()='Include']/parent::div/following-sibling::div//div[contains(@class,'select-text')]")
private WebElement includeDropdown;


@FindBy(xpath = "(//input[@placeholder='Type for hints...'])[2]")
private WebElement supervisorName;


@FindBy(xpath = "//label[text()='Job Title']/parent::div/following-sibling::div//div[contains(@class,'select-text')]")
private WebElement jobTitleDropdown;

@FindBy(xpath = "//label[text()='Sub Unit']/parent::div/following-sibling::div//div[contains(@class,'select-text')]")
private WebElement subUnitDropdown;

@FindBy(xpath = "//button[text()=' Reset ']")
private WebElement resetBtn;


@FindBy(xpath = "//button[text()=' Search ']")
private WebElement searchBtn;


public PIMPage(WebDriver driver) {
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

public void enterEmployeeName(String name) {
    employeeName.sendKeys(name);
}

public void enterEmployeeId(String id) {
    employeeId.sendKeys(id);
}

public void employmentStatusDropdown()
{
	employmentStatusDropdown.click();
}

public void includeDropdown()
{
	includeDropdown.click();
}

public void enterSupervisorName(String name) {
    supervisorName.sendKeys(name);
}

public void jobTitleDropdown()
{
	jobTitleDropdown.click();
}

public void subUnitDropdown()
{
	subUnitDropdown.click();
}


public void clickSearch() {
    searchBtn.click();
}