package org.sparksql;

import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import org.apache.spark.sql.SparkSession;

import static org.apache.spark.sql.functions.*;

public class AnalyseIncidents {

    public static void main(String[] args) {
        SparkSession ss = SparkSession.builder()
                .appName("Incidents Analytics")
                .master("local[*]")
                .getOrCreate();

        ss.sparkContext().setLogLevel("ERROR");  // show only error logs

        Dataset<Row> dfIncidents = ss.read()
                .option("multiline", true)
                .option("header", true)
                .option("inferSchema", true)
//                .option("delimiter", ";")  separator of columns
                .csv("incidents.csv");

        System.out.println("Number of incidents by service: ");
        dfIncidents.groupBy("service")
                .agg(count("*").as("nbr_incidents"))
                .show();

        System.out.println("Show the two years with the most incidents.");
        dfIncidents.withColumn("order_year", year(to_date(col("date"), "yy-mm-dd")))
                .groupBy("order_year")
                .agg(count("*").as("nbr_incidents"))
                .orderBy(col("nbr_incidents").desc())
                .limit(2)
                .show();
    }
}
