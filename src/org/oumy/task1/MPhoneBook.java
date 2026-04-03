package org.oumy.task1;

import java.sql.ResultSet;
import java.util.Properties;
import org.compiere.util.DB;
import org.compiere.model.Query;

/**
 * Classe MPhoneBook pour la table My_PhoneBook
 * Logique : Gestion automatique du premier numéro par défaut et nettoyage des doublons.
 */
public class MPhoneBook extends X_My_PhoneBook {

    private static final long serialVersionUID = 1L;

    public MPhoneBook(Properties ctx, int My_PhoneBook_ID, String trxName) {
        super(ctx, My_PhoneBook_ID, trxName);
        System.out.println("=== [OUMY] CONSTRUCTEUR MPHONEBOOK APPELÉ ===");
    }

    public MPhoneBook(Properties ctx, ResultSet rs, String trxName) {
        super(ctx, rs, trxName);
        System.out.println("=== [OUMY] CONSTRUCTEUR MPHONEBOOK RS APPELÉ ===");
    }

  
    public static MPhoneBook getDefaultForBPartner(Properties ctx, int bPartnerId, String trxName) {
        return new Query(ctx, Table_Name, "C_BPartner_ID = ? AND IsDefault = 'Y'", trxName)
                .setParameters(bPartnerId)
                .first();
    }

    @Override
    protected boolean beforeSave(boolean newRecord) {
        System.out.println("=== [OUMY] MPHONEBOOK BEFORESAVE CALLED ===");

        
        if (newRecord) {
            int existingCount = DB.getSQLValue(
                get_TrxName(),
                "SELECT COUNT(*) FROM " + Table_Name + " WHERE C_BPartner_ID = ?",
                getC_BPartner_ID()
            );
            
            System.out.println("=== [OUMY] NOMBRE DE TÉLÉPHONES EXISTANTS : " + existingCount);
            
            if (existingCount == 0) {
                System.out.println("=== [OUMY] PREMIER TÉLÉPHONE : MISE À JOUR AUTO EN 'DEFAULT' ===");
                setIsDefault(true);
            }
        }

        if (isDefault()) {
            System.out.println("=== [OUMY] NETTOYAGE DES AUTRES NUMÉROS PAR DÉFAUT ===");
            
            DB.executeUpdateEx(
                "UPDATE " + Table_Name +
                " SET IsDefault = 'N'" +
                " WHERE C_BPartner_ID = ?" +
                " AND " + Table_Name + "_ID != ?",
                new Object[]{ getC_BPartner_ID(), get_ID() },
                get_TrxName()
            );
        }
        
        return true;
    }
}