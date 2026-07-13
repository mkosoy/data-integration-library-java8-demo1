// Copyright 2021 LinkedIn Corporation. All rights reserved.
// Licensed under the BSD-2 Clause license.
// See LICENSE in the project root for license information.

package com.linkedin.cdi.jdbcclient;

import com.linkedin.cdi.util.Database;
import org.testng.Assert;
import org.testng.annotations.Test;


@Test
public class DatabaseTest {
  @Test
  public void testFromUrl() {
    Database mySqlDb = Database.fromUrl("jdbc:mysql://localhost:3036/test");
    Assert.assertEquals(mySqlDb, Database.MYSQL);
  }

  @Test
  public void testGetName() {
    Database mySqlDb = Database.fromUrl("jdbc:mysql://localhost:3036/test");
    Assert.assertEquals(mySqlDb.getName(), "MySql");
  }

  @Test
  public void testGetDbType() {
    Database mySqlDb = Database.fromUrl("jdbc:mysql://localhost:3036/test");
    Assert.assertEquals(mySqlDb.getDbType(), "mysql");
  }

  @Test
  public void getDefaultDriver() {
    Database mySqlDb = Database.fromUrl("jdbc:mysql://localhost:3036/test");
    Assert.assertEquals(mySqlDb.getDefaultDriver(), "com.mysql.cj.jdbc.Driver");
  }
}
