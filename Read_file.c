#include<stdio.h>
#include<fcntl.h>  // file control 
#include<unistd.h> // universal standard.h


int main()
{
   int fd = 0;
   int Ret = 0;
   char Arr[20];  // rikama cup

   fd = open("Marvellous.txt",O_RDWR);

   if(fd == -1)
   {
        printf("Unable to open file\n");
   }
   else
   {
        printf("File gets opened with fd : %d\n",fd);

        Ret = read(fd,Arr,6);

        printf("%d bytes gets read from the file\n",Ret);

        printf("%s\n",Arr);   // offset of marvellous - marvel
   }

   close(fd);
   
   return 0;
}