package com.wm.app.b2b.server;

import com.newrelic.api.agent.Trace;
import com.newrelic.api.agent.weaver.Weave;
import com.newrelic.api.agent.weaver.Weaver;
import com.newrelic.instrumentation.webmethods.b2bserver.WebMethodsUtils;

@Weave
public class HTTPDispatch {

	HTTPState gState;

	@Trace(dispatcher = true)
	protected boolean handleRequest(boolean var1) throws java.io.IOException, AccessException {
		if (gState != null) {
			WebMethodsUtils.acceptInboundHeaders(gState.getRequestHeader());
		}
		return Weaver.callOriginal();
	}
}
