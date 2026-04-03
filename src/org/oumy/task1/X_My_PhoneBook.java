/******************************************************************************
 * Product: iDempiere ERP & CRM Smart Business Solution                       *
 * Copyright (C) 1999-2012 ComPiere, Inc. All Rights Reserved.                *
 * This program is free software, you can redistribute it and/or modify it    *
 * under the terms version 2 of the GNU General Public License as published   *
 * by the Free Software Foundation. This program is distributed in the hope   *
 * that it will be useful, but WITHOUT ANY WARRANTY, without even the implied *
 * warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.           *
 * See the GNU General Public License for more details.                       *
 * You should have received a copy of the GNU General Public License along    *
 * with this program, if not, write to the Free Software Foundation, Inc.,    *
 * 59 Temple Place, Suite 330, Boston, MA 02111-1307 USA.                     *
 * For the text or an alternative of this public license, you may reach us    *
 * ComPiere, Inc., 2620 Augustine Dr. #245, Santa Clara, CA 95054, USA        *
 * or via info@compiere.org or http://www.compiere.org/license.html           *
 *****************************************************************************/
/** Generated Model - DO NOT CHANGE */
package org.oumy.task1;

import java.sql.ResultSet;
import java.util.Properties;
import org.compiere.model.*;

/** Generated Model for My_PhoneBook
 *  @author iDempiere (generated)
 *  @version Release 13 - $Id$ */
@org.adempiere.base.Model(table="My_PhoneBook")
public class X_My_PhoneBook extends PO implements I_My_PhoneBook, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20260401L;

    /** Standard Constructor */
    public X_My_PhoneBook (Properties ctx, int My_PhoneBook_ID, String trxName)
    {
      super (ctx, My_PhoneBook_ID, trxName);
      /** if (My_PhoneBook_ID == 0)
        {
			setC_BPartner_ID (0);
			setIsDefault (false);
// N
			setMy_PhoneBook_ID (0);
			setName (null);
        } */
    }

    /** Standard Constructor */
    public X_My_PhoneBook (Properties ctx, int My_PhoneBook_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, My_PhoneBook_ID, trxName, virtualColumns);
      /** if (My_PhoneBook_ID == 0)
        {
			setC_BPartner_ID (0);
			setIsDefault (false);
// N
			setMy_PhoneBook_ID (0);
			setName (null);
        } */
    }

    /** Standard Constructor */
    public X_My_PhoneBook (Properties ctx, String My_PhoneBook_UU, String trxName)
    {
      super (ctx, My_PhoneBook_UU, trxName);
      /** if (My_PhoneBook_UU == null)
        {
			setC_BPartner_ID (0);
			setIsDefault (false);
// N
			setMy_PhoneBook_ID (0);
			setName (null);
        } */
    }

    /** Standard Constructor */
    public X_My_PhoneBook (Properties ctx, String My_PhoneBook_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, My_PhoneBook_UU, trxName, virtualColumns);
      /** if (My_PhoneBook_UU == null)
        {
			setC_BPartner_ID (0);
			setIsDefault (false);
// N
			setMy_PhoneBook_ID (0);
			setName (null);
        } */
    }

    /** Load Constructor */
    public X_My_PhoneBook (Properties ctx, ResultSet rs, String trxName)
    {
      super (ctx, rs, trxName);
    }

    /** AccessLevel
      * @return 3 - Client - Org
      */
    protected int get_AccessLevel()
    {
      return accessLevel.intValue();
    }

    /** Load Meta Data */
    protected POInfo initPO (Properties ctx)
    {
      POInfo poi = POInfo.getPOInfo (ctx, Table_ID, get_TrxName());
      return poi;
    }

    public String toString()
    {
      StringBuilder sb = new StringBuilder ("X_My_PhoneBook[")
        .append(get_ID()).append(",Name=").append(getName()).append("]");
      return sb.toString();
    }

	@Deprecated(since="13") // use better methods with cache
	public org.compiere.model.I_C_BPartner getC_BPartner() throws RuntimeException
	{
		return (org.compiere.model.I_C_BPartner)MTable.get(getCtx(), org.compiere.model.I_C_BPartner.Table_ID)
			.getPO(getC_BPartner_ID(), get_TrxName());
	}

	/** Set Business Partner.
		@param C_BPartner_ID Identifies a Business Partner
	*/
	public void setC_BPartner_ID (int C_BPartner_ID)
	{
		if (C_BPartner_ID < 1)
			set_ValueNoCheck (COLUMNNAME_C_BPartner_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_C_BPartner_ID, Integer.valueOf(C_BPartner_ID));
	}

	/** Get Business Partner.
		@return Identifies a Business Partner
	  */
	public int getC_BPartner_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_C_BPartner_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Description.
		@param Description Optional short description of the record
	*/
	public void setDescription (String Description)
	{
		set_Value (COLUMNNAME_Description, Description);
	}

	/** Get Description.
		@return Optional short description of the record
	  */
	public String getDescription()
	{
		return (String)get_Value(COLUMNNAME_Description);
	}

	/** Set Comment/Help.
		@param Help Comment or Hint
	*/
	public void setHelp (String Help)
	{
		set_Value (COLUMNNAME_Help, Help);
	}

	/** Get Comment/Help.
		@return Comment or Hint
	  */
	public String getHelp()
	{
		return (String)get_Value(COLUMNNAME_Help);
	}

	/** Set Default.
		@param IsDefault Default value
	*/
	public void setIsDefault (boolean IsDefault)
	{
		set_Value (COLUMNNAME_IsDefault, Boolean.valueOf(IsDefault));
	}

	/** Get Default.
		@return Default value
	  */
	public boolean isDefault()
	{
		Object oo = get_Value(COLUMNNAME_IsDefault);
		if (oo != null)
		{
			 if (oo instanceof Boolean)
				 return ((Boolean)oo).booleanValue();
			return "Y".equals(oo);
		}
		return false;
	}

	/** Set Phone Book.
		@param My_PhoneBook_ID Phone Book
	*/
	public void setMy_PhoneBook_ID (int My_PhoneBook_ID)
	{
		if (My_PhoneBook_ID < 1)
			set_ValueNoCheck (COLUMNNAME_My_PhoneBook_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_My_PhoneBook_ID, Integer.valueOf(My_PhoneBook_ID));
	}

	/** Get Phone Book.
		@return Phone Book	  */
	public int getMy_PhoneBook_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_My_PhoneBook_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set My_PhoneBook_UU.
		@param My_PhoneBook_UU My_PhoneBook_UU
	*/
	public void setMy_PhoneBook_UU (String My_PhoneBook_UU)
	{
		set_Value (COLUMNNAME_My_PhoneBook_UU, My_PhoneBook_UU);
	}

	/** Get My_PhoneBook_UU.
		@return My_PhoneBook_UU	  */
	public String getMy_PhoneBook_UU()
	{
		return (String)get_Value(COLUMNNAME_My_PhoneBook_UU);
	}

	/** Set Name.
		@param Name Alphanumeric identifier of the entity
	*/
	public void setName (String Name)
	{
		set_Value (COLUMNNAME_Name, Name);
	}

	/** Get Name.
		@return Alphanumeric identifier of the entity
	  */
	public String getName()
	{
		return (String)get_Value(COLUMNNAME_Name);
	}

	/** Set Phone.
		@param Phone Identifies a telephone number
	*/
	public void setPhone (String Phone)
	{
		set_ValueNoCheck (COLUMNNAME_Phone, Phone);
	}

	/** Get Phone.
		@return Identifies a telephone number
	  */
	public String getPhone()
	{
		return (String)get_Value(COLUMNNAME_Phone);
	}

	/** Set Search Key.
		@param Value Search key for the record in the format required - must be unique
	*/
	public void setValue (String Value)
	{
		set_Value (COLUMNNAME_Value, Value);
	}

	/** Get Search Key.
		@return Search key for the record in the format required - must be unique
	  */
	public String getValue()
	{
		return (String)get_Value(COLUMNNAME_Value);
	}
}