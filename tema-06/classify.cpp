#include <iostream>
#include <string>
using namespace std;
string classify(int n){
    if (n == 0){
        return "zero";
    }
    else if (n > 0){
        if (n % 2 == 0){
            return "pozitiv, par";
        } 
    else {
        return "pozitiv, impar";
        }
    } 
    else{
        if (n % 2 == 0){
            return "negativ, par";
        }
        else{
            return "negativ, impar";
        }
    }
}
int main() {
    cout << "-8 -> " << classify(-8) << "\n";
    cout << "0  -> " << classify(0) << "\n";
    cout << "13 -> " << classify(13) << "\n";
    return 0;
}