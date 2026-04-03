package org.task1.factory;

import java.sql.ResultSet;
import java.util.Properties;
import org.adempiere.base.IModelFactory;
import org.compiere.model.PO;
import org.compiere.util.CLogger;
import org.compiere.util.Env;
import org.oumy.task1.MCallHistory;
import org.oumy.task1.MPhoneBook;

/**
 * Factory centrale pour le plugin Oumy
 * Lie les tables de la base de données aux classes Java personnalisées
 */
public class MyModelFactory implements IModelFactory {

    private static final CLogger log = CLogger.getCLogger(MyModelFactory.class);

    @Override
    public Class<?> getClass(String tableName) {
        // Log en warning pour qu'il soit bien visible dans la console Eclipse
        log.warning("=== [OUMY FACTORY] Demande pour la table : " + tableName + " ===");
        
        // Utilisation de Table_Name pour une compatibilité parfaite avec le dictionnaire
        if (MPhoneBook.Table_Name.equalsIgnoreCase(tableName)) {
            return MPhoneBook.class;
        }
        if (MCallHistory.Table_Name.equalsIgnoreCase(tableName)) {
            return MCallHistory.class;
        }
        return null;
    }

    @Override
    public PO getPO(String tableName, int Record_ID, String trxName) {
        Properties ctx = Env.getCtx();
        
        if (MPhoneBook.Table_Name.equalsIgnoreCase(tableName)) {
            return new MPhoneBook(ctx, Record_ID, trxName);
        }
        if (MCallHistory.Table_Name.equalsIgnoreCase(tableName)) {
            return new MCallHistory(ctx, Record_ID, trxName);
        }
        
        return null;
    }

    @Override
    public PO getPO(String tableName, ResultSet rs, String trxName) {
        Properties ctx = Env.getCtx();
        
        if (MPhoneBook.Table_Name.equalsIgnoreCase(tableName)) {
            return new MPhoneBook(ctx, rs, trxName);
        }
        if (MCallHistory.Table_Name.equalsIgnoreCase(tableName)) {
            return new MCallHistory(ctx, rs, trxName);
        }
        
        return null;
    }
}