#include <iostream>
using namespace std;
class Dreptunghi{
private:
    double latime;
    double inaltime;
public:
    Dreptunghi(double l, double h) : latime(l), inaltime(h) {}
    double aria(){
        return latime * inaltime;
    }
    void setLatime(double l){
        if (l > 0){
            latime = l;
        } 
        else{
            cout << "Valoare invalida pentru latime: " << l << "\n";
        }
    }
};
int main(){
    Dreptunghi d(4, 2.5);
    cout << "Aria inainte: " << d.aria() << "\n";
    d.setLatime(-2);
    cout << "Aria dupa: " << d.aria() << "\n";
    return 0;
}