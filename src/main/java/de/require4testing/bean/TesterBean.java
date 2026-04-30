package de.require4testing.bean;

import de.require4testing.entity.Tester;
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
public class TesterBean implements Serializable {

    private Tester tester;
    private List<Tester> testers;

    private transient EntityManagerFactory emf;
    private transient EntityManager em;

    @PostConstruct
    public void init() {
        emf = Persistence.createEntityManagerFactory("require4testingPU");
        em = emf.createEntityManager();
        tester = new Tester();
        loadTesters();
    }

    public void save() {
        em.getTransaction().begin();
        em.persist(tester);
        em.getTransaction().commit();

        tester = new Tester();
        loadTesters();
    }

    public void loadTesters() {
        testers = em.createQuery("SELECT t FROM Tester t", Tester.class).getResultList();
    }

    public Tester getTester() {
        return tester;
    }

    public void setTester(Tester tester) {
        this.tester = tester;
    }

    public List<Tester> getTesters() {
        return testers;
    }

    public void setTesters(List<Tester> testers) {
        this.testers = testers;
    }
}