package client_springci;

import java.net.URI;

import client.BaseJAXWSTestRunner;

public class SpringTestRunner extends BaseJAXWSTestRunner {

	protected static final URI DOMAIN = URI.create("default");

	@Override
    public String invokeTest( String input ) throws Exception {
//		TestService service = SCAClientFactory.newInstance(DOMAIN).getService(TestService.class, testConfiguration.getServiceName());
		TestService service = TuscanyRuntimeBridge.instance.node.getService(TestService.class, testConfiguration.getServiceName());
		return service.testIt(input);
    }
	
}
