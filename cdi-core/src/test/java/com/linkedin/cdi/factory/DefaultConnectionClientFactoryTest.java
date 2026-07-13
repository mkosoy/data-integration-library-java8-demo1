// Copyright 2021 LinkedIn Corporation. All rights reserved.
// Licensed under the BSD-2 Clause license.
// See LICENSE in the project root for license information.

package com.linkedin.cdi.factory;

import org.apache.gobblin.configuration.State;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.testng.annotations.BeforeMethod;
import org.testng.Assert;
import org.testng.annotations.Test;

import static org.mockito.Mockito.*;


public class DefaultConnectionClientFactoryTest {
  private HttpClientBuilder httpClientBuilder;

  private CloseableHttpClient closeableHttpClient;

  @BeforeMethod
  public void setUp() {
    httpClientBuilder = Mockito.mock(HttpClientBuilder.class);
    closeableHttpClient = Mockito.mock(CloseableHttpClient.class);
  }

  /**
   * Test whether an Apache HttpClient is produced as expected
   */
  @Test
  public void testGet() {
    DefaultConnectionClientFactory factory = new DefaultConnectionClientFactory();
    try (MockedStatic<HttpClientBuilder> mocked = mockStatic(HttpClientBuilder.class)) {
      mocked.when(HttpClientBuilder::create).thenReturn(httpClientBuilder);
      when(httpClientBuilder.build()).thenReturn(closeableHttpClient);
      Assert.assertEquals(factory.getHttpClient(new State()), closeableHttpClient);
    }
  }
}