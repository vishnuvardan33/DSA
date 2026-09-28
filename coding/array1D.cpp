#include <iostream>
using namespace std;

int main() {
    int n=23; 
   int ans=-1;
 
    for (int i = 2; i < n; i++) {
        if(n%i==0){
           ans=0;
        }else{
           ans=1;
        }
    }
    return ans;
}
   