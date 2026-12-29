/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package listasdoblescirculares;

/**
 *
 * @author LEGION
 */
public class listaLD {

    public NodoLD L = null;

    public void adicionaInicio(double e) {
        NodoLD q = new NodoLD();
        q.dato = e;
        if (L == null) {
            q.sigte = null;
            q.ant = null;
            L = q;

        } else {
            NodoLD r = L.ant;
            q.sigte = L;
            L.ant = q;
            q.ant = r;
            L = q;
        }
    }

    public void adicionaFinald(double e) {

        NodoLD q = new NodoLD();
        q.dato = e;
        if (L == null) {
            q.sigte = null;
            q.ant = null;
            L = q;
        } else {

            NodoLD r = L;
            while (r.sigte != null) {
                r = r.sigte;
            }
            r.sigte = q;
            q.ant = r;
            q.sigte = null;
            L.ant = q;
        }
    }

    public String Listar() {
        
        String s = " ";
        if (L != null) {
            NodoLD r = L;
            while(r.sigte != L){
                s = s + " " + r.dato;
                r = r.sigte;
            }
             s = s + " " + r.dato;
        }
        return s;
    }

    public void adicionaAntes(double e, double x) {
        if (L != null) {
            NodoLD r = L;
            while (r != null && r.dato != x) {
                r = r.sigte;
            }

            if (r == L && r.dato == x) {
                adicionaInicio(e);

            } else {
                if (r.dato == x) {
                    NodoLD q = new NodoLD();
                    q.dato = e;
                    q.ant = r.ant;
                    r.ant.sigte = q;
                    q.sigte = r;
                    r.ant = q;
                }
            }
        }
    }

    public void adicionaDespues(double e, double x) {
        if (L != null) {
            NodoLD r = L;
            while (r != null && r.dato != x) {
                r = r.sigte;
            }
            if (r.sigte == null && r.dato == x) {
                adicionaFinald(e);
            } else {
                if (r.dato == x) {
                    NodoLD q = new NodoLD();
                    q.dato = e;
                    q.sigte = r.sigte;
                    r.sigte.ant = q;
                    r.sigte = q;
                    q.ant = r;
                }
            }
        }
    }

    public void eliminaInicio() {
        if (L != null) {
            if (L.ant == null && L.sigte == null) {
                L = null;
            } else {
                NodoLD r = L;
                L = L.sigte;
                L.ant = null;
                r = null;
            }
        }
    }

    public void eliminaFinal() {
        if (L != null) {
            if (L.ant == L.sigte) {
                L = null;

            } else {
                NodoLD r = L;
                while (r.sigte != null) {
                    r = r.sigte;
                }
                r.ant.sigte = null;
                r = null;
            }
        }
    }

    public void eliminaX(double x) {
        if (L != null) {
            if (L.ant == L.sigte && L.dato == x) {
                L = null;
            } else {
                NodoLD r = L;
                while (r != null && r.dato != x) {
                    r = r.sigte;

                }
                if (L == r && r.dato == x) {
                    eliminaFinal();
                } else {
                    if (r.sigte == null && r.dato == x){
                        eliminaFinal();
                    } else {

                        r.ant.sigte = r.sigte;
                        r.sigte.ant = r.ant;
                    }
                }
            }
        }
    }
}

