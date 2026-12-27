package com.github.nagyesta.lowkeyvault.parallel;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.nagyesta.lowkeyvault.http.ApacheHttpClientProvider;
import org.junit.platform.suite.api.*;

import static com.github.nagyesta.lowkeyvault.context.TestContextConfig.DEFAULT_CONTAINER_URL;
import static io.cucumber.core.options.Constants.*;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("com/github/nagyesta/lowkeyvault/certificates/BackupAndRestoreCertificates.feature")
@SelectClasspathResource("com/github/nagyesta/lowkeyvault/certificates/CreateCertificates.feature")
@SelectClasspathResource("com/github/nagyesta/lowkeyvault/certificates/DeleteCertificates.feature")
@SelectClasspathResource("com/github/nagyesta/lowkeyvault/certificates/GetCertificatePolicies.feature")
@SelectClasspathResource("com/github/nagyesta/lowkeyvault/certificates/ImportCertificates.feature")
@SelectClasspathResource("com/github/nagyesta/lowkeyvault/certificates/ListCertificates.feature")
@SelectClasspathResource("com/github/nagyesta/lowkeyvault/certificates/ListDeletedCertificates.feature")
@SelectClasspathResource("com/github/nagyesta/lowkeyvault/certificates/RenewCertificates.feature")
@SelectClasspathResource("com/github/nagyesta/lowkeyvault/keys/BackupAndRestoreKeys.feature")
@SelectClasspathResource("com/github/nagyesta/lowkeyvault/keys/CreateKeys.feature")
@SelectClasspathResource("com/github/nagyesta/lowkeyvault/keys/DeleteKeys.feature")
@SelectClasspathResource("com/github/nagyesta/lowkeyvault/keys/EncryptWithKeys.feature")
@SelectClasspathResource("com/github/nagyesta/lowkeyvault/keys/GetKeys.feature")
@SelectClasspathResource("com/github/nagyesta/lowkeyvault/keys/ImportKeys.feature")
@SelectClasspathResource("com/github/nagyesta/lowkeyvault/keys/ListDeletedKeys.feature")
@SelectClasspathResource("com/github/nagyesta/lowkeyvault/keys/ListKeys.feature")
@SelectClasspathResource("com/github/nagyesta/lowkeyvault/keys/RandomData.feature")
@SelectClasspathResource("com/github/nagyesta/lowkeyvault/keys/RotateKeys.feature")
@SelectClasspathResource("com/github/nagyesta/lowkeyvault/keys/SignWithKeys.feature")
@SelectClasspathResource("com/github/nagyesta/lowkeyvault/secrets/BackupAndRestoreSecrets.feature")
@SelectClasspathResource("com/github/nagyesta/lowkeyvault/secrets/CreateSecrets.feature")
@SelectClasspathResource("com/github/nagyesta/lowkeyvault/secrets/DeleteSecrets.feature")
@SelectClasspathResource("com/github/nagyesta/lowkeyvault/secrets/GetSecrets.feature")
@SelectClasspathResource("com/github/nagyesta/lowkeyvault/secrets/ListDeletedSecrets.feature")
@SelectClasspathResource("com/github/nagyesta/lowkeyvault/secrets/ListSecrets.feature")
@SelectClasspathResource("com/github/nagyesta/lowkeyvault/management/Management.feature")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "com.github.nagyesta.lowkeyvault")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "com.github.nagyesta.abortmission.booster.cucumber.AbortMissionPlugin,"
        + "html:build/reports/cucumber/cucumber-parallel-report.html")
@ConfigurationParameter(key = OBJECT_FACTORY_PROPERTY_NAME, value = "io.cucumber.picocontainer.PicoFactory")
public class RunParallelCucumberTest {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    @BeforeSuite
    public static void beforeSuit() throws InterruptedException {
        new ApacheHttpClientProvider(DEFAULT_CONTAINER_URL)
                .getLowkeyVaultManagementClient(OBJECT_MAPPER)
                .verifyConnectivity(300, 200,
                        () -> new AssertionError("Lowkey-Vault instance is not running."));
    }
}
