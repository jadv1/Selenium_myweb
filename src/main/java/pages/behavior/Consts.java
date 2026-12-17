package pages.behavior;

public class Consts {
    //LOCATORS
    public static final int sec1=1;
    public static final int sec2=2;
    public static final int sec3=3;
    public static final int sec5=5;
    public static final int DEFLTWidth=800;
    public static final int DEFLTHgh=500;

    public static final String a = "a";
    public static final String h1 = "h1";
    public static final String td = "td";
    public static final String tbody = "tbody";
    public static final String id_prefix = "[id^= \"%s\"]";
    public static final String id_ = "[id=\"%s\"]";
    public static final String not = ":not(%s)";
    public static final String notAtt = ":not([%s])";
    public static final String id_suffix = "[id$= \"%s\"]";
    public static final String inputValue = "input[value=\"%s\"]";
    public static final String inputName = "input[name=\"%s\"]";
    public static final String inputName_suff = "input[name$=\"%s\"]";
    public static final String inputId = "input[id=\"%s\"]";
    public static final String inputType = "input[type=\"%s\"]";
    public static final String type_ = "[type=\"%s\"]";
    public static final String href = "[href=\"%s\"]";
    public static final String divRowIndex = "div[row-index=\"%s\"]";
    public static final String tdTitle = "td[title=\"%s\"]";
    public static final String tdTitle_prefix = "td[title^=\"%s\"]";
    public static final String tdElementtype = "td[elementtype=\"%s\"]";
    public static final String liTitle = "li[title=\"%s\"]";
    public static final String buttonTitle = "button[title=\"%s\"]";
    public static final String buttonArial = "button[aria-label=\"%s\"]";
    public static final String cancel = "Cancel";
    public static final String trTabindex = "tr[tabindex=\"%s\"]";
    public static final String relatedAttachmentsLink_ = "relatedAttachmentsLink";
    public static final String class_dropdown_ = ".dropdown-toggle.button.actimizeIconButton";
    public static final String next_ = "_nextButton";
    public static final String next = "nextButton";
    public static final String finish = "finishButton";
    public static final String ID_gridR = "gridR";
    public static final String option = "option";
    public static final String _tabDb = "group-0-label-0";
    public static final String _tabPr = "group-0-label-1";
    public static final String _tabts = "group-0-label-2";
    public static final String _tabsa = "group-0-label-3";
    public static final String agreLink = "/";
    public static final String damaLink = "/dmani";
    public static final String p_agre = "mat-card-content div > p";
    public static final String p_dama = "mat-card-content p";
    // ===================================== Keys =====================================
    public static final String kpos = "pos";
    public static final String kIdCssSelector = "IdCssSelector";
    public static final String kmenuListItem = "menuListItem";
    public static final String kMethodName = "MethodName";
    public static final String koption = "option";

    public static final String urlmyweb = "http://localhost:4200";
//    public static final String urlmyweb = "https://www.jadv.site";

    // ===================================== MESSAGES =====================================

    public static final String MSG_entering_cache = "Entering catch: ";

    // ===================================== PARAGRAPHS =====================================
    public static final String P_Groupby_1 = "Using aggregate functions allows us to perform calculated operations over all rows that meet certain condition (or over all rows in the table), but when we need to perform these operations depending on a perticular cretaria, group by can help us with that.";
    public static final String P_Groupby_2 = "It's also valid ORDER BY 2 or ORDER BY SUM(subj_cred)";
    public static final String P_Having_1 = "Once the calculated information over the groups of rows is obtained using the group by, it is possible to filter these results and showing only those we need using the having clause. Having is to group by the same as Where is to Select-From.";
    public static final String P_Having_2 = "The condition of the Having clause is not necessarily over the calculus to show, e.g.:";

    public static final String p_dm_1 = "In order to modify the database, we can use 3 commands INSERT, DELETE, and UPDATE";
    public static final String p_dm_2 = "To enter new data into a database, we'll use the SQL INSERT command. The minimal expression comprises two clauses: INTO and VALUES.";
    public static final String p_dm_3 = "Register a new teacher with the following information:";
    public static final String p_dm_4 = "Sometimes we are not interested in—or are unable to—assign values to each and every column, or we will do so in an order different from the one specified in the CREATE TABLE statement that defined the table. Specifying a list of columns before VALUES allows you to tell the system which columns will have values and what those values are. This list of columns must include columns with NOT NULL specification and no default value. Columns with NULL allowed or DEFAULT values are the ones that can be left out.";
    public static final String p_dm_5 = "Register a teacher with ID number 88 and the name George Dan";
    public static final String p_dm_6 = "Advice: Get into the habit of always selecting the columns you want to assign values to, whether or not they are all the columns in the table.";
    public static final String p_dm_7 = "It is possible to insert the result of a query instead of specifying the exact list of values to be inserted. This allows us to insert multiple rows into a table with a single operation, there will be as many rows inserted as the number of rows the SELECT statement returns.";
    public static final String p_dm_8 = "Let's say we need to populate a temporary table ( teachers_temp ) we created that has as fields (ID and name), with the same data as our table teachers has. The following query will do the job:";
    public static final String p_dm_9 = "DELETE allows us to delete the rows in a table (relation). Rows are deleted from only one table at a time. Nevertheless, the deletion may propagate to rows in other relations if Referential Triggered Actions are specified in the referential integrity constraints of the DDL.";
    public static final String p_dm_10 = "As in others SQL queries, when using the WHERE clause, 0 or several tuples are deleted. If no WHERE clause is used, all tuples will be deleted and the table remains empty. In case we want to remove also the table, the DROP TABLE command must be used.";
    public static final String p_dm_11 = "UPDATE allows us to modify the information contained in a relation.";

    // ===================================== LABELS =====================================
    public static final String db_agr_ttl = "Agreggation";
}
