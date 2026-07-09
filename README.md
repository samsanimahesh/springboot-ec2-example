**Background about EC2:**
</br>
The purpose of Amazon EC2 (Elastic Compute Cloud) is to provide virtual servers in AWS where you can run applications and workloads without purchasing physical hardware.

**Step1:** Go to AWS EC2 service and click on Launch instances <br>
![EC2 Setup](./images/img.png)

Provide a name here and select any OS image of your choice (I used Amazon linux)

**Step2:** Select the instance type and Create key value pair(this key value pair is required to connect to EC2 instance from your local host). Download this key file

![EC2 Setup](./images/img_1.png)


**Step 3:** Create Network settings, you might have to create VPC, Subnet
![EC2 Setup](./images/Network_settings.png)

**Step 4:** Created VPC</br>
![EC2 Setup](./images/VPC.png)

**Step 5:** Created Subnet </br>
![EC2 Setup](./images/subnet.png)

**Step 6:** EC2 running instance </br>
![EC2 Setup](./images/EC2_running.png)


**Step 7:** Create a security group with inbound and outbound rules </br>
![EC2 Setup](./images/security_group.png)



Next, Login to EC2 instance by using below command. You need the .pem file that you downloaded while creating the keyvalue pair.
![EC2 Setup](./images/ssh_connect.png)

1.	Go to the location where you downloaded your file
2.	Find the ssh connection parameters by clicking on connect button in the EC2 instance page. You will find the command to connect to your instance.
3.	chmod 400 ec2keyvaluepair.pem
4.	ssh -i "ec2keyvaluepair.pem" ec2-user@ec2-52-32-45-156.us-west-2.compute.amazonaws.com


5.	Install Java in the image using command(I am using Java 17) sudo yum install java-17-amazon-corretto-devel
6.	Verify Java is installed by using java -version command.
7.	Copy your jar file to using command scp -i "ec2keyvaluepair.pem" spring-ec2-example-0.0.1-SNAPSHOT.jar ec2-user@ec2-52-32-45-156.us-west-2.compute.amazonaws.com:/home/ec2-user
8.	Verify your application is up and running

For my testing purpose, I have run my application on 8080 port and I created my inbound rules using the same port. 







