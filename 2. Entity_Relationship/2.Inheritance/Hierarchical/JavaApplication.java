class JavaApplication {
	public static void execution() {
		Oracle oracle = new Oracle();
		oracle.url = "www.oracledb.com";
		oracle.username = "oraclebd";
		oracle.password = "oracle@123";
		oracle.displayOracleDBInfo();
		oracle.connection();
		oracle.crudOperation();
		oracle.disconnected();
		System.out.println();

		MySQL mysql = new MySQL();
		mysql.url = "www.mysqldb.com";
		mysql.username = "mysqlbd";
		mysql.password = "mysql@123";

		mysql.displayMySQLDBInfo();
		mysql.connection();
		mysql.crudOperation();
		mysql.disconnected();
	}
}