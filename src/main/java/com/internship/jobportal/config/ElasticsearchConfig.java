//package com.internship.jobportal.config;
//
//import org.jetbrains.annotations.NotNull;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.context.annotation.Profile;
//import org.springframework.data.elasticsearch.client.ClientConfiguration;
//import org.springframework.data.elasticsearch.client.elc.ElasticsearchConfiguration;
//
//
//@Configuration
////@Profile("!deployment")
//public class ElasticsearchConfig extends ElasticsearchConfiguration {
//
//	@Value("${spring.data.elasticsearch.rest.host-and-port}")
//	private String hostAndPort;
//	@Value("${spring.data.elasticsearch.rest.username}")
//	private String username;
//	@Value("${spring.data.elasticsearch.rest.password}")
//	private String password;
//
//	@Override
//	public @NotNull ClientConfiguration clientConfiguration() {
//		return ClientConfiguration.builder()
//			.connectedTo(hostAndPort)
//			.withBasicAuth(username, password)
//			.build();
//	}
//}
//
