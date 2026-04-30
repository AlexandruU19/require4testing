package de.require4testing.bean;

import de.require4testing.entity.Requirement;
import de.require4testing.entity.TestCase;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class TestCaseBean implements Serializable {

    private TestCase testCase;
    private List<TestCase> testCases;
    private List<Requirement> requirements;
    private Long selectedRequirementId;

    private transient EntityManagerFactory emf;
    private transient EntityManager em;

    @PostConstruct
    public void init() {
        emf = Persistence.createEntityManagerFactory("require4testingPU");
        em = emf.createEntityManager();
        testCase = new TestCase();
        loadRequirements();
        loadTestCases();
    }

    public void save() {
        Requirement requirement = em.find(Requirement.class, selectedRequirementId);
        testCase.setRequirement(requirement);

        em.getTransaction().begin();
        em.persist(testCase);
        em.getTransaction().commit();

        testCase = new TestCase();
        selectedRequirementId = null;
        loadTestCases();
    }

    public void loadRequirements() {
        requirements = em.createQuery("SELECT r FROM Requirement r", Requirement.class).getResultList();
    }

    public void loadTestCases() {
        testCases = em.createQuery("SELECT t FROM TestCase t", TestCase.class).getResultList();
    }

    public TestCase getTestCase() {
        return testCase;
    }

    public void setTestCase(TestCase testCase) {
        this.testCase = testCase;
    }

    public List<TestCase> getTestCases() {
        return testCases;
    }

    public void setTestCases(List<TestCase> testCases) {
        this.testCases = testCases;
    }

    public List<Requirement> getRequirements() {
        return requirements;
    }

    public void setRequirements(List<Requirement> requirements) {
        this.requirements = requirements;
    }

    public Long getSelectedRequirementId() {
        return selectedRequirementId;
    }

    public void setSelectedRequirementId(Long selectedRequirementId) {
        this.selectedRequirementId = selectedRequirementId;
    }
}