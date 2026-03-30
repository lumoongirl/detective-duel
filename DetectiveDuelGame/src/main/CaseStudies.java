package main;

public class CaseStudies {

    public static CaseStudyData getCaseStudy(int id) {
        return switch (id) {
            case 1 -> new CaseStudyData(
            		"Case Study: Carbon Emissions from Power Generation in Drax Power Station",
            		"""
            		Overview:
            		Power plants generate electricity for homes and businesses but also produce significant carbon emissions. Burning fuel releases greenhouse gases that contribute to climate change and air pollution.

            		Location:
            		Drax Power Station, North Yorkshire, England 
            		- One of the largest power stations in the UK
            		- Supplies electricity to millions of homes
            		- Located in a major energy production region

            		Causes:
            		- Burning fuels to generate electricity releases large amounts of carbon dioxide (CO₂)
            		- Continuous energy demand from homes, businesses, and industry increases power generation
            		- Large-scale power stations operate for long periods to meet national electricity needs

            		Impacts:
            		Environmental impacts
            		- Increased greenhouse gas emissions contributing to climate change
            		- Air pollution from gases released during electricity generation
            		- Environmental pressure from energy production and resource use

            		Human and social impacts
            		- Health concerns related to air pollution in nearby areas
            		- Public debate about balancing energy production with environmental protection
            		- Communities near power stations affected by industrial activity and infrastructure


            		""",
            		"/assets/drax.png",
            		"assets/drax.png",

                    CaseStudyPanel.stats(
                    		"Drax Power Station capacity:", "3.9 GW",
                    		"Major source:", "Electricity generation produces significant CO₂",
                    		"Homes powered:", "Millions of UK homes"
                    )
            );

            case 2 -> new CaseStudyData(
                    "Case Study: High Carbon Emissions in a UK Residential Area",
                    """
                    Overview:
                    Carbon emissions in residential areas are a major contributor to climate change and poor air quality in the UK.
                    Location:
This case study focuses on Tower Hamlets, an inner-London borough with a high population density and extensive residential housing.                

Causes:
The main sources of carbon emissions in Tower Hamlets include:

- Heavy road traffic, including cars, buses, taxis, and delivery vehicles

- High reliance on petrol and diesel vehicles

- Gas-powered central heating used in most homes

- Older housing stock with poor insulation, leading to energy inefficiency

- High population density increasing overall energy demand

Residential heating is a significant issue, particularly during winter months when gas boilers are used continuously.
                
Impacts:
Environmental impacts

- Increased levels of carbon dioxide (CO₂) contributing to climate change

- Poor air quality, including high concentrations of nitrogen dioxide (NO₂)

- Contribution to the urban heat island effect

Human and social impacts

- Higher risk of respiratory and cardiovascular diseases

- Increased cases of asthma, particularly in children

- Reduced quality of life for residents living near busy roads

Tower Hamlets has some of the highest air pollution–related health risks in London due to its proximity to major roads and high traffic volumes.
                
                    """,
                    "/assets/case2.png",
                    "assets/case2.png",
                    CaseStudyPanel.stats(
                            "London’s total CO2", "28.61 million tonnes of CO₂",
                            "Transport", "49% of nitrogen oxide emissions",
                            "Average CO2 footprint in the UK", "12.7 tonnes of CO₂e per year"
                    )
            );

            case 3 -> new CaseStudyData(
            		"Case Study: Deforestation in the Amazon Rainforest",
                    """
    Overview:
    Deforestation is when forests are cut down, cleared, or burned for the purpose of using the land for farming, cattle ranching, building roads and cities, or other human activities.

    The Amazon rainforest is the largest rainforest in the world spanning across 9 countries. It contains 10% of all species on Earth and stores 120 billion tonnes of carbon and exchanges. The future of the Amazon rainforest is important for the global carbon cycle, biodiversity, and the well-being of humanity.

    Carbon Emissions:
    The Amazon rainforest plays a vital role in regulating the Earth’s climate by absorbing carbon dioxide. Deforestation halts this process, leaving more carbon dioxide in the atmosphere. Estimates suggest that deforestation accounts for around 12-20% of global greenhouse gas emissions. 

    Loss of Biodiversity:
    Deforestation results in loss of biodiversity by destroying habitats and eliminating food resources, which results in species becoming endangered, with an estimated 137 plant, animal, and insect species lost daily due to deforestation, as they cannot survive outside of their natural habitats.

    Soil Erosion:
    Deforestation causes the soil to be left exposed to heavy rainfall, leading to erosion. The removal of the topsoil makes the land less fertile, meaning little vegetation will grow. This results in farmers increasing the use of fertilisers for lost nutrients.
                    """,
                    "/assets/case4.png",
                    "assets/case4.png",
                    CaseStudyPanel.stats(
                    		"Pasture and Cattle Ranching - ",
                            "highest",
                            "Tree Felling and Logging - ", "low"
                    )
            );
            case 4 -> new CaseStudyData(
                    "Case Study: Impact of Air Pollution Caused by Factories",
                    """
                   Overview:
Factories play a major role in air pollution by releasing harmful pollutants, during processes like combustion and manufacturing. Industrial activity is a major source of greenhouse gasses in the atmosphere with around 80% of US emissions coming from power generation and industrial production. These greenhouse gasses emitted cause environmental damage, as sulfur dioxide, a byproduct of burning fossil fuels, can react with other components in the air and create acid rain, damaging ecosystems and infrastructure. As well as environmental damage, as these pollutants build up in the atmosphere, they can create smog and contribute to long-term respiratory problems for nearby communities.


Gasses Emitted by Factories:
- Carbon Dioxide
- Carbon Monoxide
- Nitrogen Oxides & Sulphur Dioxide
- Particulate Matter (Soot)
       
Solutions:
Investing in Renewable Energy Sources: replacing traditional fossil fuels with sustainable suppliers like wind or solar can significantly reduce energy consumption and reduce greenhouse gas emissions.
Enhancing Energy Efficiency in Operations: factories can reduce their energy consumption by upgrading older building with energy efficient lighting and insulation.
                    """,
                    "/assets/case3.png",
                    "assets/case3.png",
                    CaseStudyPanel.stats(
                    		"Waste - ",
                            "4% lowest",
                            "Power Industry - ", " 29% highest"
                    )
            );
            
            case 5 -> new CaseStudyData(
                    "Case Study: Water Pollution from Algal Blooms in the UK",
                    """
                    Location: Lake Windermere

                    Causes:
                    The main contributors to algal blooms in UK freshwater bodies include:

                    Agricultural runoff containing fertilisers and animal waste.
                    Sewage discharges from wastewater treatment plants.
                    Urban runoff, especially after heavy rainfall.
                    Increased water temperatures linked to climate change.
                    In the case of Lake Windermere, treated and untreated sewage releases combined with agricultural runoff have significantly increased nutrient levels.

                    Impacts:
                    Environmental impacts -
                    Algae block sunlight, reducing photosynthesis in aquatic plants.
                    Oxygen depletion (hypoxia) causes fish and invertebrate deaths.
                    Loss of biodiversity and disruption of food chains

                    Human and economic impacts
                    Some algae (cyanobacteria) release toxins harmful to humans and animals.
                    Reduced water quality affects drinking water supplies.
                    Tourism and recreational activities such as swimming and boating decline

                    Responses and Management:
                    Improved wastewater treatment to remove nutrients.
                    Regulation of agricultural fertiliser use.
                    Creation of buffer zones near rivers and lakes.
                    Public monitoring and reporting of algal bloom events.
                    """,
                    "/assets/case1.jpg",
                    "assets/case1.jpg",
                    CaseStudyPanel.stats(
                            "Phosphorus pollution", "↑ 52%",
                            "Annual cost", "£75 million"
                    )
            ); 
            case 6 -> new CaseStudyData(
            		"Case Study: Waste Processing and Recycling Emissions in London",
            		"""
            		Overview:
            		Recycling facilities help reduce the amount of waste sent to landfill and support the reuse of materials such as plastic, paper, and metal. However, recycling processes can still produce carbon emissions through waste transportation, energy use in machinery, and the treatment of materials that cannot be recycled. Large recycling centres therefore play an important role in waste management while also contributing to environmental impacts.

            		Location:
            		Edmonton EcoPark Recycling Facility, North London

            		Causes:
            		- Diesel trucks transporting waste and recyclable materials to the facility
            		- Energy used by machinery for sorting, shredding, and processing waste
            		- Materials that cannot be recycled being sent to landfill or energy recovery

            		Impacts:
            		Environmental impacts
            		- Increased carbon emissions from waste transport and facility operations
            		- Air pollution from vehicles and waste processing activities
            		- Methane emissions from waste that eventually ends up in landfill


            		Human and social impacts
            		- Increased traffic and noise around waste processing facilities
            		- Concerns about air quality for people living nearby
            		- Public debate about the environmental impact of large recycling centres
            		""",
            		"/assets/recycling.png",
            		"assets/recycling.png",
                    CaseStudyPanel.stats(
                    		"Waste processed:", "700,000 tonnes of waste per year",
                    		"UK recycling rate:", "44% ",
                    		"Methane impact:", "28× more powerful than CO₂"
                    )
            ); 
            default -> null;
        };
    }
}