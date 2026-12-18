package se.fk.rimfrost.framework.bff.informationsaccess;

/**
 * Regeltjänstens GET-svar: datat som ska visas, tillsammans med informationsaccess-data.
 *
 * <p>Används som returtyp i BFF:ens REST-klient, t.ex.
 * {@code InformationsaccessResponse<GetDataResponse> getData(String handlaggningId)}.
 *
 * @param <T> typen på datat som regeltjänsten returnerar
 */
public record InformationsaccessResponse<T>(T data, Informationsaccess informationsaccess)
{
}
