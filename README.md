# DroneHub-DJI-Controller
This repository contains the demo code to communicate with the DroneHub Server and DroneHub Client. The code uses DJI's Mobile SDK V4 which is only compatible with certain DJI drones: https://developer.dji.com/products/#!/mobile

# About the Controller
With this application, it is possible to send and receive commands through sockets from the DroneHub server. At the moment the application supports:

1. Send the current telemetry of the drone (position, battery level, etc.)
2. Receive waypoint mission commands (virtual stick commands)
3. Send events with images.

The application also supports P2P video streaming to another device on the same network, however, it is not compatible with the current version of the client. You can find the source code in the `VideoStreaming` folder (app/src/main/VideoStreaming).

As the application is also compatible with consumer level drones, the waypoint missions performed by sending virtual stick commands to the drone. At higher speeds, the drone might pass its designated waypoint, and we therefore recommend flying at lower speeds for the best experience (below 5 m/s).

The application has been tested on a DJI Smart Controller, and we cannot guarantee it is compatible with other devices. 

# Setup
After the Gradle script has run, please insert your own API key for the DJI SDK in the AndroidManifest.xml (app/src/main/AndroidManifest.xml). You can create an API key if you have a developer account: https://developer.dji.com.