package ru.example.bdd;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;

/**
 * Точка входа для Maven/IDE.
 *
 * Surefire не умеет сам находить .feature-файлы (они не классы), поэтому
 * JUnit Platform Suite запускает движок Cucumber и указывает ему:
 * - где лежат features (classpath-пакет features);
 * - где искать step definitions и hooks (пакет ru.example.bdd);
 * - какие плагины отчёта включить.
 */
@Suite
@IncludeEngines("cucumber")
@SelectPackages("features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "ru.example.bdd")
@ConfigurationParameter(
        key = PLUGIN_PROPERTY_NAME,
        value = "pretty, html:target/cucumber-report.html"
)
public class RunCucumberTest {
}
