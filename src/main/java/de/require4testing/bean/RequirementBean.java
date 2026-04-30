package de.require4testing.bean;

import de.require4testing.entity.Requirement;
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
public class RequirementBean implements Serializable {

    private Requirement requirement;
    private List<Requirement> requirements;

    private transient EntityManagerFactory emf;
    private transient EntityManager em;

    @PostConstruct
    public void init() {
        emf = Persistence.createEntityManagerFactory("require4testingPU");
        em = emf.createEntityManager();
        requirement = new Requirement();
        loadRequirements();
    }

    public void save() {
        em.getTransaction().begin();
        em.persist(requirement);
        em.getTransaction().commit();

        requirement = new Requirement();
        loadRequirements();
    }

    public void loadRequirements() {
        requirements = em.createQuery("SELECT r FROM Requirement r", Requirement.class)
                .getResultList();
    }

    public Requirement getRequirement() {
        return requirement;
    }

    public void setRequirement(Requirement requirement) {
        this.requirement = requirement;
    }

    public List<Requirement> getRequirements() {
        return requirements;
    }

    public void setRequirements(List<Requirement> requirements) {
        this.requirements = requirements;
    }
}