# Ocean's Delight: Expanded Polymer Patch

This server-side add-on maps the Ocean's Delight: Expanded feast block and items to Polymer-compatible vanilla representations and serves the upstream assets in a resource pack.

## Install

Install Fabric Loader 0.19.5 or newer, Java 25 or newer, Fabric API, Polymer 0.17.5 for Minecraft 26.2, Farmer's Delight Refabricated, Ocean's Delight: Expanded, and this patch on the server. Enable Polymer resource-pack hosting and have clients accept the generated pack. Clients do not need the patch or content mods.

Clean build, combined server startup, overlay registration, and resource-pack generation passed. A real vanilla-client join and visual/gameplay checks have not been completed; the feast appearance and gameplay parity are unverified.

Ocean's Delight: Expanded is a community-maintained version of Ocean's Delight by Scouter456: https://modrinth.com/mod/oceans-delight-expanded/ . Upstream source: https://github.com/lyricalfrog3/oceans_delight_expanded . This independent patch is not affiliated with those authors.

## Data and license

The patch registers overlays at startup and asks Polymer to include assets from the installed Expanded mod. It has no telemetry or custom network protocol. Patch source is MIT. Upstream code/assets are not copied into this patch. FactoryTools is bundled by the built mod; its MIT license is retained inside the nested jar as `META-INF/jars/factorytools-0.11.2+26.2.jar!/LICENSE_factorytools`.
