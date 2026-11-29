package com.example.orders.architecture;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.lang.ArchRule;
import org.junit.jupiter.api.Test;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

class OrientationTest {
    @Test
    void given_orders_code_when_imported_then_domain_does_not_depend_on_web() {
        // Given: domain code must stay independent of the web package.
        ArchRule domainDoesNotDependOnWeb = noClasses()
                .that().resideInAPackage("..domain..")
                .should().dependOnClassesThat().resideInAPackage("..web..");

        // When: ArchUnit imports the compiled application classes.
        JavaClasses classes = new ClassFileImporter()
                .withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_TESTS)
                .importPackages("com.example.orders");

        // Then: the imported classes satisfy the rule.
        domainDoesNotDependOnWeb.check(classes);
    }
}
