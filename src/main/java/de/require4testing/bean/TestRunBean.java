package de.require4testing.bean;

import de.require4testing.entity.TestRun;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

@Named
@ViewScoped
public class TestRunBean implements Serializable {

    private TestRun testRun;
    private List<TestRun> testRuns;
    private String plannedDateInput;

    private transient EntityManagerFactory emf;
    private transient EntityManager em;

    @PostConstruct
    public void init() {
        emf = Persistence.createEntityManagerFactory("require4testingPU");
        em = emf.createEntityManager();
        testRun = new TestRun();
        plannedDateInput = "";
        loadTestRuns();
    }

    public void save() {
        testRun.setPlannedDate(LocalDate.parse(plannedDateInput));

        em.getTransaction().begin();
        em.persist(testRun);
        em.getTransaction().commit();

        testRun = new TestRun();
        plannedDateInput = "";
        loadTestRuns();
    }

    public void loadTestRuns() {
        testRuns = em.createQuery("SELECT t FROM TestRun t", TestRun.class).getResultList();
    }

    public TestRun getTestRun() {
        return testRun;
    }

    public void setTestRun(TestRun testRun) {
        this.testRun = testRun;
    }

    public List<TestRun> getTestRuns() {
        return testRuns;
    }

    public void setTestRuns(List<TestRun> testRuns) {
        this.testRuns = testRuns;
    }

    public String getPlannedDateInput() {
        return plannedDateInput;
    }

    public void setPlannedDateInput(String plannedDateInput) {
        this.plannedDateInput = plannedDateInput;
    }
}