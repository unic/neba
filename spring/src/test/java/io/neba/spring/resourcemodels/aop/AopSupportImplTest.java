package io.neba.spring.resourcemodels.aop;

import org.junit.Test;
import org.springframework.aop.framework.Advised;
import org.springframework.aop.framework.ProxyFactory;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Olaf Otto
 */
public class AopSupportImplTest {
    private static class Model {
        Model() {}
    }

    private Object model;
    private Object modelForInjection;

    private AopSupportImpl testee = new AopSupportImpl();

    @Test
    public void testTargetInstanceIsReturnedForAopAdvisedBeans() {
        withAdvisedModel();
        prepareModelForFieldInjection();
        assertModelForInjectionIsTargetOfAdvisedModel();
    }

    @Test
    public void testSameInstanceIsReturnedForNonAopModel() {
        withNonAdvisedModel();
        prepareModelForFieldInjection();
        assertModelForInjectionIsOriginalModel();
    }

    private void assertModelForInjectionIsOriginalModel() {
        assertThat(this.modelForInjection).isSameAs(this.model);
    }

    private void withNonAdvisedModel() {
        this.model = new Object();
    }

    private void assertModelForInjectionIsTargetOfAdvisedModel() {
        assertThat(this.modelForInjection).isExactlyInstanceOf(Model.class);
    }

    private void prepareModelForFieldInjection() {
        this.modelForInjection = this.testee.prepareForFieldInjection(this.model);
    }

    private void withAdvisedModel() {
        ProxyFactory factory = new ProxyFactory(new Model());
        factory.setProxyTargetClass(true);
        Object proxy = factory.getProxy();
        assertThat(proxy).isInstanceOf(Advised.class);
        this.model = proxy;
    }
}