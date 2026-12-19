create table if not exists todos (
    id bigserial primary key,
    title varchar(200)  not null constraint chk_todos_title_min_3_chr check(length(trim(title)) > 2),
    description text,
    status varchar(15) not null default 'TODO' constraint chk_todos_status check (status in ('TODO', 'IN_PROGRESS', 'DONE')),
    priority varchar(10) not null default 'MEDIUM' constraint chk_todos_priority check (priority in ('LOW', 'MEDIUM', 'HIGH')),
    due_date timestamptz,
    created_at timestamptz not null default now(),
    updated_at timestamptz not null default now()
);

create index if not exists idx_todos_status on todos (status);
create index if not exists idx_todos_priority on todos (priority);
