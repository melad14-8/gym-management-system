package data;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import model.Member;
import model.Trainer;
import model.GymClass;
import model.Payment;
import model.UserAccount;

public class FileManager {

    // ================= SAVE MEMBER =================

    public static void saveMember(Member member) {

        try {

            BufferedWriter writer =
                    new BufferedWriter(new FileWriter("members.txt", true));

            writer.write(member.getName() + "," +
                    member.getPhone() + "," +
                    member.getAge());

            writer.newLine();

            writer.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ================= LOAD MEMBERS =================

    public static java.util.List<Member> loadMembers() {

        java.util.List<Member> members =
                new java.util.ArrayList<>();

        try {

            BufferedReader reader =
                    new BufferedReader(new FileReader("members.txt"));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length >= 3) {

                    String name = data[0];
                    String phone = data[1];
                    int age = Integer.parseInt(data[2]);

                    Member member =
                            new Member(name, phone, age);

                    members.add(member);
                }
            }

            reader.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return members;
    }

    // ================= SAVE ALL MEMBERS =================

    public static void saveAllMembers(
            java.util.List<Member> members) {

        try {

            BufferedWriter writer =
                    new BufferedWriter(new FileWriter("members.txt", false));

            for (Member member : members) {

                writer.write(member.getName() + "," +
                        member.getPhone() + "," +
                        member.getAge());

                writer.newLine();
            }

            writer.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ================= SAVE TRAINER =================

    public static void saveTrainer(Trainer trainer) {

        try {

            BufferedWriter writer =
                    new BufferedWriter(new FileWriter("trainers.txt", true));

            writer.write(trainer.getName() + "," +
                    trainer.getSpecialization() + "," +
                    trainer.getPhone());

            writer.newLine();

            writer.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ================= SAVE CLASS =================

    public static void saveGymClass(GymClass gymClass) {

        try {

            BufferedWriter writer =
                    new BufferedWriter(new FileWriter("classes.txt", true));

            writer.write(gymClass.getClassName() + "," +
                    gymClass.getTrainerName() + "," +
                    gymClass.getTime() + "," +
                    gymClass.getCapacity());

            writer.newLine();

            writer.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ================= SAVE PAYMENT =================

    public static void savePayment(Payment payment) {

        try {

            BufferedWriter writer =
                    new BufferedWriter(new FileWriter("payments.txt", true));

            writer.write(payment.getMemberName() + "," +
                    payment.getSubscriptionType() + "," +
                    payment.getAmount() + "," +
                    payment.getPaymentDate());

            writer.newLine();

            writer.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ================= SAVE USER =================

    public static void saveUser(UserAccount user) {

        try {

            BufferedWriter writer =
                    new BufferedWriter(new FileWriter("users.txt", true));

            writer.write(user.getName() + "," +
                    user.getUsername() + "," +
                    user.getPassword() + "," +
                    user.getPhone() + "," +
                    user.getAge());

            writer.newLine();

            writer.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ================= LOGIN CHECK =================

    public static boolean checkUserLogin(
            String username,
            String password) {

        try {

            BufferedReader reader =
                    new BufferedReader(new FileReader("users.txt"));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length >= 3) {

                    if (data[1].equals(username)
                            && data[2].equals(password)) {

                        reader.close();

                        return true;
                    }
                }
            }

            reader.close();

        } catch (Exception e) {
            return false;
        }

        return false;
    }

    // ================= GET PASSWORD =================

    public static String getPasswordByUsername(
            String username) {

        try {

            BufferedReader reader =
                    new BufferedReader(new FileReader("users.txt"));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length >= 3) {

                    if (data[1].equals(username)) {

                        reader.close();

                        return data[2];
                    }
                }
            }

            reader.close();

        } catch (Exception e) {
            return null;
        }

        return null;
    }
    public static java.util.List<Trainer> loadTrainers() {

    java.util.List<Trainer> trainers = new java.util.ArrayList<>();

    try {

        BufferedReader reader = new BufferedReader(new FileReader("trainers.txt"));

        String line;

        while ((line = reader.readLine()) != null) {

            String[] data = line.split(",");

            if (data.length >= 3) {

                String name = data[0];
                String specialization = data[1];
                String phone = data[2];

                Trainer trainer = new Trainer(name, specialization, phone);

                trainers.add(trainer);
            }
        }

        reader.close();

    } catch (Exception e) {
        return trainers;
    }

    return trainers;
}

public static void saveAllTrainers(java.util.List<Trainer> trainers) {

    try {

        BufferedWriter writer = new BufferedWriter(new FileWriter("trainers.txt", false));

        for (Trainer trainer : trainers) {

            writer.write(trainer.getName() + ","
                    + trainer.getSpecialization() + ","
                    + trainer.getPhone());

            writer.newLine();
        }

        writer.close();

    } catch (IOException e) {
        e.printStackTrace();
    }
}
public static java.util.List<GymClass> loadGymClasses() {

    java.util.List<GymClass> classes = new java.util.ArrayList<>();

    try {
        BufferedReader reader = new BufferedReader(new FileReader("classes.txt"));

        String line;

        while ((line = reader.readLine()) != null) {
            String[] data = line.split(",");

            if (data.length >= 4) {
                String className = data[0];
                String trainerName = data[1];
                String time = data[2];
                int capacity = Integer.parseInt(data[3]);

                classes.add(new GymClass(className, trainerName, time, capacity));
            }
        }

        reader.close();

    } catch (Exception e) {
        return classes;
    }

    return classes;
}

public static void saveAllGymClasses(java.util.List<GymClass> classes) {

    try {
        BufferedWriter writer = new BufferedWriter(new FileWriter("classes.txt", false));

        for (GymClass gymClass : classes) {
            writer.write(gymClass.getClassName() + ","
                    + gymClass.getTrainerName() + ","
                    + gymClass.getTime() + ","
                    + gymClass.getCapacity());

            writer.newLine();
        }

        writer.close();

    } catch (IOException e) {
        e.printStackTrace();
    }
}
public static java.util.List<Payment> loadPayments() {

    java.util.List<Payment> payments = new java.util.ArrayList<>();

    try {
        BufferedReader reader = new BufferedReader(new FileReader("payments.txt"));

        String line;

        while ((line = reader.readLine()) != null) {
            String[] data = line.split(",");

            if (data.length >= 4) {
                String memberName = data[0];
                String subscriptionType = data[1];
                double amount = Double.parseDouble(data[2]);
                String paymentDate = data[3];

                payments.add(new Payment(memberName, subscriptionType, amount, paymentDate));
            }
        }

        reader.close();

    } catch (Exception e) {
        return payments;
    }

    return payments;
}

public static void saveAllPayments(java.util.List<Payment> payments) {

    try {
        BufferedWriter writer = new BufferedWriter(new FileWriter("payments.txt", false));

        for (Payment payment : payments) {
            writer.write(payment.getMemberName() + ","
                    + payment.getSubscriptionType() + ","
                    + payment.getAmount() + ","
                    + payment.getPaymentDate());

            writer.newLine();
        }

        writer.close();

    } catch (IOException e) {
        e.printStackTrace();
    }
}
}