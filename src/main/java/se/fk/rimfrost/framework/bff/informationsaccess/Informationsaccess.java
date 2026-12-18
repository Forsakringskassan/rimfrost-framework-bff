package se.fk.rimfrost.framework.bff.informationsaccess;

import java.util.UUID;

/** Informationsaccess-data som regeltjänsten skickar med i sitt GET-svar. */
public record Informationsaccess(UUID uppgiftId,UUID regelId,String regelVersion,Anvandare anvandare){}
