package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class pollBuilderPage {

	private WebDriver driver;
	
	
	@CacheLookup
	@FindBy(xpath="//h1[contains(text(),'Poll Builder')]")
	public WebElement pageHeading;
	
	@CacheLookup
	@FindBy(xpath="//h3[contains(text(),'Add new question')]")
	public WebElement pageText;
	
	@CacheLookup
	@FindBy(xpath="//button[contains(text(),'Add new question')]")
	public WebElement addQuestionBtn;
	
	@CacheLookup
	@FindBy(xpath="//span[contains(text(),'Poll Builder')]")
	public WebElement PollBuilder;
	
	@CacheLookup
	@FindBy(xpath="//button[contains(text(),'Presenter Tools')]")
	WebElement PresenterToolsTab;
	
	@CacheLookup
	@FindBy(xpath="//span[contains(text(),'Save question')]")
	WebElement saveQuestionBtn;
	
	@CacheLookup
	@FindBy(id="title")
	WebElement title;
	
	@CacheLookup
	@FindBy(id="question")
	WebElement question;
	
	@CacheLookup
	@FindBy(id="Single choice1")
	WebElement singleChoice;
	
	@CacheLookup
	@FindBy(id="Rating3")
	WebElement ratingChoice;
	
	@CacheLookup
	@FindBy(id="range-1-105")
	WebElement ratingOneToTen;
	
	@CacheLookup
	@FindBy(id="Freeform text entry4")
	WebElement freeFormTextChoice;
	
	@CacheLookup
	@FindBy(xpath="//input[@placeholder='Enter choice text']")
	WebElement questionChoice;
	
	@CacheLookup
	@FindBy(xpath="//span[contains(text(),'Add choice')]")
	WebElement addChoice;
	
	@CacheLookup
	@FindBy(id="Pie Chart1")
	WebElement visualizationTypePieChart;
	
	@CacheLookup
	@FindBy(id="No visualizationno-vis")
	WebElement visualizationTypeNoVisual;
	
	@CacheLookup
	@FindBy(xpath="//input[@name='single-correct-answer']")
	WebElement singleCorrectAnswer;
	
	public pollBuilderPage(WebDriver driver){
		
		 this.driver = driver;
		 PageFactory.initElements(driver, this);
	}
	
	public void pollBuilderClick() {
    	PollBuilder.click();
    }
	
	public void PresenterToolsTabClick() {
    	PresenterToolsTab.click();
	}
	
	public void addQuestionBtnClick() {
		addQuestionBtn.click();
	}
	
	public void saveQuestionClick() {
		saveQuestionBtn.click();
	}
	
	public void singleChoiceClick() {
		singleChoice.click();
	}
	
	public void enterTitle() {
		title.sendKeys("Test Title");
	}
	
	public void enterQuestion() {
		question.sendKeys("Test question");
	}
	
	public void selectSingleChoice() {
		singleChoice.click();
	}
	
	public void clickOnAddChoice() {
		addChoice.click();
	}
	
	public void selectVisualizationType() {
		visualizationTypePieChart.click();
	}
	
	
	public void entetQuestionChoice1() {
		questionChoice.sendKeys("A");
	}
	
	public void entetQuestionChoice2() {
		questionChoice.sendKeys("B");
	}
	
	public void addChoiceClick() {
		addChoice.click();
	}
	
	public void ratingChoice() {
		ratingChoice.click();
	}
	public void createRatingQuestion() {
		
		//singleChoiceClick();
		ratingChoice();
		ratingOneToTen.click();
		visualizationTypeNoVisual.click();
		enterTitle();
		enterQuestion();
		saveQuestionClick();
	}
	
	public void createNewQuestion() {
		
		enterTitle();
		enterQuestion();
		selectSingleChoice();
		/*
		entetQuestionChoice1();
		singleCorrectAnswer.click();
		addChoiceClick();
		entetQuestionChoice2();
		visualizationTypePieChart.click();
		
		saveQuestionClick();
		*/
	}
}
