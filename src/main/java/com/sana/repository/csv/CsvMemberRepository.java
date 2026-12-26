
package com.sana.repository.csv;

import com.sana.repository.MemberRepository;
import com.sana.model.Member;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
@Profile("csv")
public class CsvMemberRepository implements MemberRepository {

    private final File file;

    public CsvMemberRepository(
            @Value("${library.csv.directory:./data}") String directoryPath) {
        File directory = new File(directoryPath);

        if (!directory.exists() && !directory.mkdirs()) {
            throw new IllegalStateException(
                    "Could not create directory: " + directory.getAbsolutePath()
            );
        }

        this.file = new File(directory, "members.csv");

        initializeFile();
    }

    private void initializeFile() {
        if (!file.exists()) {
            try {
                CsvFileHandler.write(
                        new FileWriter(file),
                        java.util.Collections.singletonList(new String[]{
                                "id", "name", "family", "age"
                        })
                );
            } catch (IOException e) {
                throw new RuntimeException(
                        "Could not initialize members.csv", e
                );
            }
        }
    }

    @Override
    public void save(Member member) {
        List<Member> members = findAll();
        members.add(member);
        writeAll(members);
    }

    @Override
    public List<Member> findAll() {
        List<Member> members = new ArrayList<>();

        try {
            List<String[]> rows = CsvFileHandler.read(
                    new FileReader(file)
            );

            for (int i = 1; i < rows.size(); i++) {
                String[] data = rows.get(i);

                Member member = new Member(
                        Long.parseLong(data[0]),
                        data[1],
                        data[2],
                        Integer.parseInt(data[3])
                );

                members.add(member);
            }

        } catch (Exception e) {
            throw new RuntimeException(
                    "Could not read members.csv", e
            );
        }

        return members;
    }

    @Override
    public Optional<Member> findById(Long id) {
        return findAll().stream()
                .filter(member -> member.getId().equals(id))
                .findFirst();
    }

    @Override
    public boolean exists(Long id) {
        return findAll().stream()
                .anyMatch(member -> member.getId().equals(id));
    }

    @Override
    public boolean update(Member member) {
        List<Member> members = findAll();

        for (int i = 0; i < members.size(); i++) {
            if (members.get(i).getId().equals(member.getId())) {
                members.set(i, member);
                writeAll(members);
                return true;
            }
        }

        return false;
    }

    @Override
    public boolean deleteById(Long id) {
        List<Member> members = findAll();

        boolean removed = members.removeIf(
                member -> member.getId().equals(id)
        );

        if (removed) {
            writeAll(members);
        }

        return removed;
    }

    private void writeAll(List<Member> members) {
        List<String[]> rows = new ArrayList<>();

        rows.add(new String[]{
                "id", "name", "family", "age"
        });

        for (Member member : members) {
            rows.add(new String[]{
                    String.valueOf(member.getId()),
                    member.getName(),
                    member.getFamily(),
                    String.valueOf(member.getAge())
            });
        }

        try {
            CsvFileHandler.write(
                    new FileWriter(file),
                    rows
            );
        } catch (Exception e) {
            throw new RuntimeException(
                    "Could not write members.csv", e
            );
        }
    }
}
