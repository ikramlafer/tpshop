package architecture;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.lang.ArchRule;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

public class ArchitectureTest {

    static JavaClasses classes;

    @BeforeAll
    static void setup() {
        classes = new ClassFileImporter()
                .withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_TESTS)
                .importPackages("dao", "EJB", "entity", "servlets", "model");
    }

    // RÈGLE 1 : Les entités JPA doivent être dans le package entity
    @Test
    @DisplayName("Les entités doivent être dans le package entity")
    void entitiesShouldBeInEntityPackage() {
        ArchRule rule = classes()
                .that().areAnnotatedWith(jakarta.persistence.Entity.class)
                .should().resideInAPackage("entity")
                .because("Les entités JPA appartiennent à la couche entity");
        rule.check(classes);
    }

    // RÈGLE 2 : Les classes DAO doivent être dans le package dao
    @Test
    @DisplayName("Les DAO doivent être dans le package dao")
    void daoShouldBeInDaoPackage() {
        ArchRule rule = classes()
                .that().haveSimpleNameContaining("DAO")
                .should().resideInAPackage("dao")
                .because("Les DAO appartiennent à la couche persistance");
        rule.check(classes);
    }

    // RÈGLE 3 : Les Servlets ne doivent pas accéder directement au DAO
    @Test
    @DisplayName("Les Servlets ne doivent pas accéder au DAO directement")
    void servletsShouldNotAccessDAODirectly() {
        ArchRule rule = noClasses()
                .that().resideInAPackage("servlets")
                .should().dependOnClassesThat()
                .resideInAPackage("dao")
                .because("Les Servlets doivent passer par les EJBs");
        rule.check(classes);
    }

    // RÈGLE 4 : Les EJBs Stateless doivent être dans le package EJB ou dao
    @Test
    @DisplayName("Les EJBs Stateless doivent être dans EJB ou dao")
    void statelessEjbsShouldBeInCorrectPackage() {
        ArchRule rule = classes()
                .that().areAnnotatedWith(jakarta.ejb.Stateless.class)
                .should().resideInAnyPackage("EJB", "dao")
                .because("Les EJBs Stateless sont dans EJB ou dao");
        rule.check(classes);
    }

    // RÈGLE 5 : Les EJBs Stateful doivent être dans le package EJB
    @Test
    @DisplayName("Les EJBs Stateful doivent être dans le package EJB")
    void statefulEjbsShouldBeInEJBPackage() {
        ArchRule rule = classes()
                .that().areAnnotatedWith(jakarta.ejb.Stateful.class)
                .should().resideInAPackage("EJB")
                .because("Les EJBs Stateful appartiennent à la couche métier");
        rule.check(classes);
    }

    // RÈGLE 6 : model ne doit pas dépendre de EJB
    @Test
    @DisplayName("Le package model ne doit pas dépendre de EJB")
    void modelShouldNotDependOnEJB() {
        ArchRule rule = noClasses()
                .that().resideInAPackage("model")
                .should().dependOnClassesThat()
                .resideInAPackage("EJB")
                .because("model est une couche indépendante");
        rule.check(classes);
    }

    // RÈGLE 7 : entity ne doit pas dépendre de EJB ou servlets
    @Test
    @DisplayName("entity ne doit pas dépendre de EJB ou servlets")
    void entityShouldNotDependOnEJBOrServlets() {
        ArchRule rule = noClasses()
                .that().resideInAPackage("entity")
                .should().dependOnClassesThat()
                .resideInAnyPackage("EJB", "servlets")
                .because("entity est la couche la plus basse");
        rule.check(classes);
    }
}