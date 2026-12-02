# Long Pointy Stick

Long Pointy Stick is a Forge 1.20.1 addon for Epic Knights and Villager Recruits.

It registers the supplied pike, spontoon, and spear through Epic Knights' `ModItemsProvider` and uses Epic Knights `MedievalWeaponItem` / `WeaponType` behavior. When a Recruit is already holding a pike or spontoon in its main hand, has no offhand item, and remains idle for 100 server ticks, the same stack is moved to the offhand. The supplied third-person left-hand transforms point those two models upward.

Pikes and spontoons kill a horse-family entity on a successful damage event, as requested. No replacement Recruit AI or separate combat mechanic is added.

Version: 1.0.0
