
import java.util.*;


/**
 * Class Commande
 */
public class Commande {

  //
  // Fields
  //

  public money TotalPrice;
  public Element de commande new_attribute;

  public Menu m_menu choisi;
  
  //
  // Constructors
  //
  public Commande () { };
  
  //
  // Methods
  //


  //
  // Accessor methods
  //

  /**
   * Set the value of TotalPrice
   * @param newVar the new value of TotalPrice
   */
  public void setTotalPrice (money newVar) {
    TotalPrice = newVar;
  }

  /**
   * Get the value of TotalPrice
   * @return the value of TotalPrice
   */
  public money getTotalPrice () {
    return TotalPrice;
  }

  /**
   * Set the value of new_attribute
   * @param newVar the new value of new_attribute
   */
  public void setNew_attribute (Element de commande newVar) {
    new_attribute = newVar;
  }

  /**
   * Get the value of new_attribute
   * @return the value of new_attribute
   */
  public Element de commande getNew_attribute () {
    return new_attribute;
  }

  /**
   * Set the value of m_menu choisi
   * @param newVar the new value of m_menu choisi
   */
  public void setMenu choisi (Menu newVar) {
    m_menu choisi = newVar;
  }

  /**
   * Get the value of m_menu choisi
   * @return the value of m_menu choisi
   */
  public Menu getMenu choisi () {
    return m_menu choisi;
  }

  //
  // Other methods
  //

  /**
   * @param        menuitem
   */
  public void Additem(Element de Menu menuitem)
  {
  }


  /**
   * @param        menuitem
   */
  public void Deleteitem(Element de Menu menuitem)
  {
  }


}



/**
 * Class Commande_par_telephone
 */
public class Commande_par_telephone extends Commande {

  //
  // Fields
  //

  public String CallbackNumber;
  
  //
  // Constructors
  //
  public Commande_par_telephone () { };
  
  //
  // Methods
  //


  //
  // Accessor methods
  //

  /**
   * Set the value of CallbackNumber
   * @param newVar the new value of CallbackNumber
   */
  public void setCallbackNumber (String newVar) {
    CallbackNumber = newVar;
  }

  /**
   * Get the value of CallbackNumber
   * @return the value of CallbackNumber
   */
  public String getCallbackNumber () {
    return CallbackNumber;
  }

  //
  // Other methods
  //

}
