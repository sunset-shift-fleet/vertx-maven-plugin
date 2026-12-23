package io.reactiverse.vertx.maven.plugin.characterization;

import io.reactiverse.vertx.maven.plugin.components.PackageType;
import io.reactiverse.vertx.maven.plugin.components.PackagingException;
import io.reactiverse.vertx.maven.plugin.components.ServiceUtils;
import io.reactiverse.vertx.maven.plugin.mojos.Archive;
import io.reactiverse.vertx.maven.plugin.mojos.FileItem;
import io.reactiverse.vertx.maven.plugin.model.ExtraManifestKeys;
import org.junit.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class ModelCharacterizationTest {

    @Test
    public void packageTypeValues() {
        assertThat(PackageType.values())
            .containsExactly(PackageType.FAT_JAR, PackageType.JAR, PackageType.EXPLODED);
    }

    @Test
    public void manifestKeysCount() {
        assertThat(ExtraManifestKeys.values()).hasSize(12);
        assertThat(ExtraManifestKeys.valueOf("scmUrl")).isEqualTo(ExtraManifestKeys.scmUrl);
    }

    @Test
    public void packagingExceptionMessages() {
        Exception cause = new Exception("x");
        PackagingException e = new PackagingException(cause);
        assertThat(e.getMessage()).isEqualTo("Unable to build the package");
        assertThat(e.getCause()).isSameAs(cause);
        assertThat(new PackagingException("m").getMessage()).isEqualTo("m");
        assertThat(new PackagingException("m", cause).getCause()).isSameAs(cause);
    }

    @Test
    public void fileItemFluentSetters() {
        FileItem item = new FileItem().setSource("a").setDestName("b").setOutputDirectory("c");
        assertThat(item.getSource()).isEqualTo("a");
        assertThat(item.getDestName()).isEqualTo("b");
        assertThat(item.getOutputDirectory()).isEqualTo("c");
    }

    @Test
    public void defaultFatJar() {
        Archive archive = ServiceUtils.getDefaultFatJar();
        assertThat(archive.isIncludeClasses()).isTrue();
        assertThat(archive.getDependencySets()).hasSize(1);
        assertThat(archive.getDescriptorCombinationPatterns())
            .containsExactly("META-INF/services/*", "/META-INF/services/*", "META-INF/spring.*", "/META-INF/spring.*");
    }
}
