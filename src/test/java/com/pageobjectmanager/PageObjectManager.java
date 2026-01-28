package com.pageobjectmanager;

import com.pageobjectmodel.CareerProfilePage;
import com.pageobjectmodel.EducationPage;
import com.pageobjectmodel.EmploymentPage;
import com.pageobjectmodel.ITSkillsPage;
import com.pageobjectmodel.KeySkillsPage;
import com.pageobjectmodel.LoginPage;
import com.pageobjectmodel.PersonalDetailsPage;
import com.pageobjectmodel.ProfileEditingPage;
import com.pageobjectmodel.ProfileSummaryPage;
import com.pageobjectmodel.ProjectsPage;
import com.pageobjectmodel.ResumeHeadlinePage;
import com.utility.FileReaderManager;

public class PageObjectManager {
	
	private static PageObjectManager pageObjectManager;
	private FileReaderManager fileReaderManager;
	private LoginPage loginPage;
	private ProfileEditingPage profileEditingPage;
	private ResumeHeadlinePage resumeHeadlinePage;
	private EducationPage educationPage;
	private EmploymentPage employmentPage;
	private CareerProfilePage careerProfilePage;
	private ITSkillsPage iTSkillsPage;
	private KeySkillsPage keySkillsPage;
	private PersonalDetailsPage personalDetailsPage;
	private ProfileSummaryPage profileSummaryPage;
	private ProjectsPage projectsPage;
	
	public CareerProfilePage getCareerProfilePage() {
		if(careerProfilePage==null)
			careerProfilePage = new CareerProfilePage();
		return careerProfilePage;
	}
	public ITSkillsPage getiTSkillsPage() {
		if(iTSkillsPage==null)
			iTSkillsPage = new ITSkillsPage();
		return iTSkillsPage;
	}
	public KeySkillsPage getKeySkillsPage() {
		if(keySkillsPage==null)
			keySkillsPage = new KeySkillsPage();
		return keySkillsPage;
	}
	public PersonalDetailsPage getPersonalDetailsPage() {
		if(personalDetailsPage==null)
			personalDetailsPage = new PersonalDetailsPage();
		return personalDetailsPage;
	}
	public ProfileSummaryPage getProfileSummaryPage() {
		if(profileSummaryPage==null)
			profileSummaryPage = new ProfileSummaryPage();
		return profileSummaryPage;
	}
	public ProjectsPage getProjectsPage() {
		if(projectsPage==null)
			projectsPage = new ProjectsPage();
		return projectsPage;
	}
	public EmploymentPage getEmploymentPage() {
		if(employmentPage==null)
			employmentPage = new EmploymentPage();
		return employmentPage;
	}
	public EducationPage getEducationPage() {
		if(educationPage==null)
			educationPage = new EducationPage();
		return educationPage;
	}
	public ResumeHeadlinePage getResumeHeadlinePage() {
		if(resumeHeadlinePage==null)
			resumeHeadlinePage = new ResumeHeadlinePage();
		return resumeHeadlinePage;
	}
	public static PageObjectManager getPageObjectManager() {
		if(pageObjectManager == null) {
			pageObjectManager = new PageObjectManager();
		}
		return pageObjectManager;
	}
	public FileReaderManager getFileReaderManager() {
		if(fileReaderManager == null) {
			fileReaderManager = new FileReaderManager();
		}
		return fileReaderManager;
	}
	public LoginPage getLoginPage() {
		if(loginPage == null) {
			loginPage = new LoginPage();
		}
		return loginPage;
	}
	public ProfileEditingPage getProfileEditingPage() {
		if(profileEditingPage == null) {
			profileEditingPage = new ProfileEditingPage();
		}
		return profileEditingPage;
	}


	

}
