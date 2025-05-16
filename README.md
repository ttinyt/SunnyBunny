# IN2000 - Prosjektoppgave 2025

# SunnyBunny

## Introduction

In recent years, electricity prices have been a contentious topic in Norwegian societal debates. Historically, Norway has had abundant access to natural resources such as wind, mountains, rivers, and waterfalls, resulting in substantial domestic production of renewable energy. However, participation in the EU energy collaboration and ACER has led to the installation of power cables connecting Norway to the rest of Europe. This has resulted in higher and more volatile electricity prices than in the past, prompting many Norwegians to consider alternative energy sources like solar power generation.

Solar energy is a sustainable option in Norway. Although one might assume that solar panels perform poorly in northern latitudes, they actually operate optimally at minus 5°C. Moreover, modern solar technology allows for relatively high energy production even under cloudy skies. Norwegian conditions, therefore, offer excellent potential for solar energy production as long as it's not snowing.

## Project Presentation

SunnyBunny is our contribution to addressing energy challenges and the rising electricity costs faced by the Norwegian market. In collaboration with Norwegian users, we've developed an app that enables users to explore the feasibility of solar panels on their properties.

Core functionality allows users to provide their address and necessary information like roof angle, then receive detailed information and calculations specific to their location. This includes expected electricity production (kWh), anticipated savings on electricity bills, total profitability from solar panel installations, and extensive information on electricity subsidies.

## Solution Description

SunnyBunny is a multimodal solution that relies on weather data from various endpoints. We extract data from sources such as Frost, Elhub, Photovoltaic, Kartverket, and HvaKosterStrømmen. Additionally, we use GoogleMap for visual map display and address search functionality.

This data enables personalized calculations.

## How to run the app
Prerequisites
* Android Studios
* An emulator or physical Android device with API-level 24 or higher

Steps
1. Clone the repository
2. Open the project in Android Studios
3. Build and run the app

## The Team

The team consists of six members, including four prosa students and two design students. We were well equipped to tackle the challenges presented by this project and collaborated for cohesive solutions. Based on study disciplines, we naturally divided roles into "Design" and "Prosa" during our project. The former was primarily responsible for interviews, design, and user testing, while the latter focused on data modeling.

## Libraries Used

Hilt - Used for dependency injection to mangage and provide the view mdodeles. It helps with
keeping the code clean and modular.

Ktor - A HTTP client we used to fetch data from APIs such as Frost, Kartverket, Hvakosterstrommen and PVGIS.

Room - A database built on SGLite for storing app data locally.

DataStore - Used to save key-value pair like user preferences. Modern replacement for SharedPreferences.

Google Maps - Provides an interactive map and address search.

Lottie - Used to add smooth, animated visual to the app. (e.g onboarding)

Timber - Lightweight logging libary for bettet debug output.

## Sources
Frost API(https://frost.met.no/index.html) - Used to fetch weather data.

Elhub (https://api.elhub.no/) - Used to fetch information about produced solar energy. 

PVGIS (Photovoltaic Geographical Information System) (https://pvgis.com/en) - Used to fetch weather data.

HvaKosterStrømmen (https://www.hvakosterstrommen.no/strompris-api) - Used to fetch energy prices.

Kartverket (https://kartverket.no/api-og-data) - Used to fetch municiplaity id for an adrress.

LottieFiles (https://lottiefiles.com/) - Used for the animations in the app.


