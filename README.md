# WeatherBase

This project downloads rain data from SMHI's open API and saves it in a MySQL database. I use it to find out things like which month it rains the most and which days have had the most rain in Sweden.

Right now there are around 25 million observations from 2183 stations, and some of them go back to the 1800s. 
New data is supposed to be fetched every morning at 09:00 if the app is running, but the app is not hosted anywhere as of now so all fetches are manual.

It is built with Java 21, Spring Boot, MySQL and Docker. I also have Grafana running locally with a few different visualizations of the data.

![Grafana dashboard with rain data](docs/dashboard.png)

This map shows how much it rained in Sweden the day before.

![Map of yesterday's rain in Sweden](docs/map.png)

## Improvements

With this much data a lot of things were slow in the beginning. Finding the days with the most rain took 28 seconds, but after I added an index it only took 0.16 seconds.

Getting the rain per month took over a minute because it had to go through all 25 million rows. I made a separate table with the total for each station and month, and now it takes about a second. Updating that table took 5 minutes at first, but now I only update the last 4 months and that takes 1.5 seconds.

Importing new observations went from 437 to 165 seconds, mostly because I had a longer pause than needed between the stations.

Some of the data from SMHI was also wrong, for example 17280 mm of rain in one day. SMHI marks those values as uncertain, so I only use the approved ones in the statistics. My top 3 matches SMHI's official records.

## Next

I want to add more tests.
