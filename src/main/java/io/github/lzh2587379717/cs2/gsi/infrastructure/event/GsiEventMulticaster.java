/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.infrastructure.event;

import io.github.lzh2587379717.cs2.gsi.application.util.I18nMessageResolver;
import io.github.lzh2587379717.cs2.gsi.domain.event.GsiEvent;
import io.github.lzh2587379717.cs2.gsi.domain.exception.EventErrorEntry;
import io.github.lzh2587379717.cs2.gsi.domain.exception.GsiException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.context.PayloadApplicationEvent;
import org.springframework.context.event.ApplicationListenerMethodAdapter;
import org.springframework.context.event.SimpleApplicationEventMulticaster;

import java.util.Objects;

@Slf4j
public class GsiEventMulticaster extends SimpleApplicationEventMulticaster {

	private final I18nMessageResolver messageResolver;

	public GsiEventMulticaster(I18nMessageResolver messageResolver) {
		this.messageResolver = Objects.requireNonNull(messageResolver, "messageResolver must not be null");
	}

	@Override
	protected void invokeListener(ApplicationListener<?> listener, ApplicationEvent event) {
		if (!(event instanceof PayloadApplicationEvent<?> payload) || !(payload.getPayload() instanceof GsiEvent)) {
			super.invokeListener(listener, event);
			return;
		}
		try {
			super.invokeListener(listener, event);
		} catch (RuntimeException ex) {
			reportListenerError(listener, payload, ex);
		}
	}

	private void reportListenerError(ApplicationListener<?> listener, PayloadApplicationEvent<?> event, RuntimeException ex) {
		String eventName = event.getPayload().getClass().getSimpleName();
		String listenerName = resolveListenerName(listener);
		String detail = resolveExceptionDetail(ex);
		String base;
		try {
			base = messageResolver.resolve(EventErrorEntry.EVENT_LISTENER_ERROR.getI18nKey(), eventName, listenerName);
		} catch (RuntimeException resolveError) {
			base = "Failed to handle event [" + eventName + "] in listener [" + listenerName + "]";
		}
		log.error(detail.isEmpty() ? base : base + ": " + detail, ex);
	}

	private String resolveListenerName(ApplicationListener<?> listener) {
		if (listener instanceof ApplicationListenerMethodAdapter adapter) {
			return adapter.getListenerId();
		}
		Class<?> listenerClass = listener.getClass();
		String simpleName = listenerClass.getSimpleName();
		return simpleName.isEmpty() ? listenerClass.getName() : simpleName;
	}

	private String resolveExceptionDetail(RuntimeException ex) {
		if (ex instanceof GsiException gsi) {
			try {
				return messageResolver.resolve(gsi.getErrorEntry().getI18nKey(), gsi.getArgs());
			} catch (RuntimeException resolveError) {
				return gsi.getMessage();
			}
		}
		return "";
	}

}
