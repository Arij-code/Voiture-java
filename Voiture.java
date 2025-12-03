public class voiture{
    private long matricule;
    private String marque;
    private String couleur;
    public voiture{}

public voiture(long matricule,string marque,string couleur,int code secret)
{
    this.matricule=matricule;
    this.marque=marque;
    this.couleur=couleur;
    this.code secret=code secret;
}
public voiture(long m,string mar,string c)
{matricule=m;
marque=mar;
couleur=c;
}
public void set matricule(long m)
{matricule=m;}
public  void set marque(string s)
{marque=s;}
public void set couleur(string c)
{couleur=c;}
public long get matricule()
{return this.matricule;}
public string get marque()
{return this.marque;}
public string get couleur()
{return this.couleur;}
public void affiche();
{System Out.Println("matricule"=+matricule,"couleur"=+couleur,"marque"=+marque"code secret"=+code secret)} }

public class Test voiture{
    public static void main(string[]args)
    {
    Voiture v1=New(123,"mercedes","rouge",55);
        Voiture v2=New(420,"clio","rouge",);
        v1.affiche();
        v2.affiche();
        v2.set couleur("grise");
        System Out.Println(v2.get marque)

}
}