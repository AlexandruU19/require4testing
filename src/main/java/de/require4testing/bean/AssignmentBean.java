package de.require4testing.bean;

import de.require4testing.entity.TestAssignment;
import de.require4testing.entity.TestCase;
import de.require4testing.entity.TestRun;
import de.require4testing.entity.Tester;
import de.require4testing.enums.ResultStatus;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;

@Named
@ViewScoped
public class AssignmentBean implements Serializable {

    private TestAssignment testAssignment;
    private List<TestAssignment> testAssignments;

    private List<TestCase> testCases;
    private List<TestRun> testRuns;
    private List<Tester> testers;
    private List<ResultStatus> resultStatuses;

    private Long selectedTestCaseId;
    private Long selectedTestRunId;
    private Long selectedTesterId;

    private transient EntityManagerFactory emf;
    private transient EntityManager em;

    @PostConstruct
    public void init() {
        emf = Persistence.createEntityManagerFactory("require4testingPU");
        em = emf.createEntityManager();

        testAssignment = new TestAssignment();
        resultStatuses = Arrays.asList(ResultStatus.values());

        loadTestCases();
        loadTestRuns();
        loadTesters();
        loadTestAssignments();
    }

    public void save() {
        TestCase testCase = em.find(TestCase.class, selectedTestCaseId);
        TestRun testRun = em.find(TestRun.class, selectedTestRunId);
        Tester tester = em.find(Tester.class, selectedTesterId);

        testAssignment.setTestCase(testCase);
        testAssignment.setTestRun(testRun);
        testAssignment.setTester(tester);

        em.getTransaction().begin();
        em.persist(testAssignment);
        em.getTransaction().commit();

        testAssignment = new TestAssignment();
        selectedTestCaseId = null;
        selectedTestRunId = null;
        selectedTesterId = null;
        loadTestAssignments();
    }

    public void loadTestCases() {
        testCases = em.createQuery("SELECT t FROM TestCase t", TestCase.class).getResultList();
    }

    public void loadTestRuns() {
        testRuns = em.createQuery("SELECT t FROM TestRun t", TestRun.class).getResultList();
    }

    public void loadTesters() {
        testers = em.createQuery("SELECT t FROM Tester t", Tester.class).getResultList();
    }

    public void loadTestAssignments() {
        testAssignments = em.createQuery("SELECT t FROM TestAssignment t", TestAssignment.class).getResultList();
    }

    public TestAssignment getTestAssignment() {
        return testAssignment;
    }

    public void setTestAssignment(TestAssignment testAssignment) {
        this.testAssignment = testAssignment;
    }

    public List<TestAssignment> getTestAssignments() {
        return testAssignments;
    }

    public void setTestAssignments(List<TestAssignment> testAssignments) {
        this.testAssignments = testAssignments;
    }

    public List<TestCase> getTestCases() {
        return testCases;
    }

    public void setTestCases(List<TestCase> testCases) {
        this.testCases = testCases;
    }

    public List<TestRun> getTestRuns() {
        return testRuns;
    }

    public void setTestRuns(List<TestRun> testRuns) {
        this.testRuns = testRuns;
    }

    public List<Tester> getTesters() {
        return testers;
    }

    public void setTesters(List<Tester> testers) {
        this.testers = testers;
    }

    public List<ResultStatus> getResultStatuses() {
        return resultStatuses;
    }

    public void setResultStatuses(List<ResultStatus> resultStatuses) {
        this.resultStatuses = resultStatuses;
    }

    public Long getSelectedTestCaseId() {
        return selectedTestCaseId;
    }

    public void setSelectedTestCaseId(Long selectedTestCaseId) {
        this.selectedTestCaseId = selectedTestCaseId;
    }

    public Long getSelectedTestRunId() {
        return selectedTestRunId;
    }

    public void setSelectedTestRunId(Long selectedTestRunId) {
        this.selectedTestRunId = selectedTestRunId;
    }

    public Long getSelectedTesterId() {
        return selectedTesterId;
    }

    public void setSelectedTesterId(Long selectedTesterId) {
        this.selectedTesterId = selectedTesterId;
    }
}