/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.application.service;

import io.github.lzh2587379717.cs2.gsi.domain.event.GsiEvent;
import io.github.lzh2587379717.cs2.gsi.domain.exception.EventErrorEntry;
import io.github.lzh2587379717.cs2.gsi.domain.exception.GsiException;
import io.github.lzh2587379717.cs2.gsi.domain.model.GameState;
import io.github.lzh2587379717.cs2.gsi.domain.service.GsiChangeDetector;
import org.jspecify.annotations.Nullable;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.core.NestedExceptionUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class GsiEventPublisher {

	private final ApplicationEventPublisher publisher;
	private final GsiChangeDetector detector;

	public GsiEventPublisher(ApplicationEventPublisher publisher, GsiChangeDetector detector) {
		this.publisher = Objects.requireNonNull(publisher, "publisher must not be null");
		this.detector = Objects.requireNonNull(detector, "detector must not be null");
	}

	public void publishChanges(@Nullable GameState previous, GameState current) {
		List<GsiEvent> events;
		try {
			events = detector.detectChanges(previous, current);
		} catch (RuntimeException e) {
			Throwable root = NestedExceptionUtils.getMostSpecificCause(e);
			throw GsiException.builder(EventErrorEntry.EVENT_PROCESSING_FAILED)
					.args(root.getClass().getSimpleName())
					.cause(e)
					.build();
		}
		for (GsiEvent event : events) {
			try {
				publisher.publishEvent(event);
			} catch (RuntimeException e) {
				throw GsiException.builder(EventErrorEntry.EVENT_PUBLISH_FAILED)
						.args(event.getClass().getSimpleName())
						.cause(e)
						.build();
			}
		}
	}

}
