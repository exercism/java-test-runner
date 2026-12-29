package com.exercism.report;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.auto.value.AutoValue;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Map;

@AutoValue
@JsonDeserialize(builder = AutoValue_Report.Builder.class)
public abstract class Report {
	private static final ImmutableMap<String, ImmutableList<String>> DEFAULT_FEATURES =
			ImmutableMap.of("tests", ImmutableList.of("results_per_test", "task_ids"));

	@JsonProperty("status")
	public abstract String status();

	@JsonProperty("message")
	@Nullable
	public abstract String message();

	@JsonProperty("tests")
	public abstract ImmutableList<TestDetails> tests();

	@JsonProperty("features")
	public abstract ImmutableMap<String, ImmutableList<String>> features();

	public static Builder builder() {
		return new AutoValue_Report.Builder().setFeatures(DEFAULT_FEATURES);
	}

	@AutoValue.Builder
	public abstract static class Builder {
		@JsonProperty("status")
		public abstract Builder setStatus(String status);

		@JsonProperty("message")
		public abstract Builder setMessage(String message);

		@JsonProperty("tests")
		public abstract Builder setTests(List<TestDetails> tests);

		public abstract ImmutableList.Builder<TestDetails> testsBuilder();

		public final Builder addTest(TestDetails test) {
			testsBuilder().add(test);
			return this;
		}

		@JsonProperty("features")
		public abstract Builder setFeatures(Map<String, ImmutableList<String>> features);

		public abstract Report build();
	}
}
